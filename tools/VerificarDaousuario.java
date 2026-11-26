import Dao.Daousuario;
import Dao.DataSource;
import java.awt.HeadlessException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.*;
import java.util.*;
import java.util.logging.Logger;
import model.usuarios;

/**
 * Regressão local dos CRUDs, sem rede nem janelas.
 * O DAO legado notifica com JOptionPane: em modo headless, HeadlessException
 * confirma que o tratamento alcançou a notificação. NullPointerException falha.
 * Compilar e executar com o teste e o DAO no mesmo classpath (sem source-file mode).
 */
public class VerificarDaousuario {
    private static final BancoSimulado BANCO = new BancoSimulado();
    private static int verificacoes;

    public static void main(String[] args) throws Exception {
        // Configuracao sintetica: este teste nao depende do arquivo privado do banco.
        System.setProperty("balanca.db.host", "localhost");
        System.setProperty("balanca.db.port", "3306");
        System.setProperty("balanca.db.name", "banco_simulado");
        System.setProperty("balanca.db.user", "usuario_simulado");
        System.setProperty("balanca.db.password", "senha_simulada");
        System.setProperty("java.awt.headless", "true");
        if (args.length > 0 && "--reproduzir".equals(args[0])) {
            int erros = 0;
            for (Runnable operacao : operacoes(new Daousuario(null))) {
                try { operacao.run(); } catch (NullPointerException esperado) { erros++; }
            }
            exigir(erros == 5, "Esperados 5 NPEs na versão anterior; encontrados " + erros);
            System.out.println("REPRODUZIDO: os cinco CRUDs anteriores geram NullPointerException sem DataSource.");
            return;
        }
        List<Driver> originais = Collections.list(DriverManager.getDrivers());
        for (Driver driver : originais) DriverManager.deregisterDriver(driver);
        DriverManager.registerDriver(BANCO);
        try {
            verificarIndisponivel(new Daousuario(null));
            DataSource fonte = new DataSource();
            Connection conexao = fonte.getConnection();
            Field campo = DataSource.class.getDeclaredField("connection");
            campo.setAccessible(true);
            campo.set(fonte, null);
            verificarIndisponivel(new Daousuario(fonte));
            campo.set(fonte, conexao);
            BANCO.fechada = true;
            verificarIndisponivel(new Daousuario(fonte));
            BANCO.fechada = false;
            Daousuario dao = new Daousuario(fonte);
            verificarLista(dao.consulta());
            BANCO.verificarRecursos();
            verificarLista(dao.seleciona("Teste"));
            exigir("%Teste%".equals(BANCO.ultimoParametro), "Filtro de nome incorreto");
            BANCO.verificarRecursos();
            usuarios usuario = usuario();
            for (Runnable operacao : new Runnable[]{() -> dao.incluir(usuario), () -> dao.alterar(usuario), () -> dao.excluir(7)}) {
                int antes = BANCO.atualizacoes;
                notifica(operacao);
                exigir(BANCO.atualizacoes == antes + 1, "Operação de escrita não executada");
                BANCO.verificarRecursos();
            }
            BANCO.falha = "execute";
            for (Runnable operacao : operacoes(dao)) {
                notifica(operacao);
                BANCO.verificarRecursos();
            }
            BANCO.falha = "next";
            notifica(() -> dao.consulta());
            BANCO.verificarRecursos();
            notifica(() -> dao.seleciona("Teste"));
            BANCO.verificarRecursos();
            System.out.println("OK: " + verificacoes + " verificações; nulidade, conexão fechada, CRUDs e erros SQL tratados.");
            System.out.println("OK: statements/resultsets fechados; conexão compartilhada preservada; sem acesso ao banco real.");
        } finally {
            DriverManager.deregisterDriver(BANCO);
            for (Driver driver : originais) DriverManager.registerDriver(driver);
        }
    }

    private static usuarios usuario() {
        usuarios u = new usuarios();
        u.setIdUsuario(7);
        u.setNome("Teste");
        u.setEmail("teste@exemplo.invalid");
        u.setSenha("senha-sintetica");
        return u;
    }

    private static Runnable[] operacoes(Daousuario dao) {
        usuarios u = usuario();
        return new Runnable[]{() -> dao.consulta(), () -> dao.seleciona("Teste"),
            () -> dao.incluir(u), () -> dao.alterar(u), () -> dao.excluir(7)};
    }

    private static void verificarIndisponivel(Daousuario dao) {
        int antes = BANCO.preparadas;
        for (Runnable operacao : operacoes(dao)) notifica(operacao);
        exigir(BANCO.preparadas == antes, "Conexão indisponível tentou preparar SQL");
    }

    private static void verificarLista(ArrayList<usuarios> lista) {
        exigir(lista != null && lista.size() == 1, "Consulta não retornou o registro");
        usuarios u = lista.get(0);
        exigir(u.getIdUsuario() == 7 && "Teste".equals(u.getNome())
            && "teste@exemplo.invalid".equals(u.getEmail()), "Mapeamento incorreto do usuário");
        verificacoes++;
    }

    private static void notifica(Runnable operacao) {
        try {
            operacao.run();
            throw new AssertionError("Operação deveria emitir a notificação legada");
        } catch (HeadlessException esperado) {
            exigir(Arrays.stream(esperado.getStackTrace()).anyMatch(frame ->
                frame.getClassName().equals("javax.swing.JOptionPane")), "HeadlessException fora da notificação");
            verificacoes++;
        }
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static class BancoSimulado implements Driver {
        boolean fechada;
        String falha = "";
        Object ultimoParametro;
        int preparadas, statementsFechados, resultados, resultadosFechados, conexoesFechadas, atualizacoes;

        @Override public Connection connect(String url, Properties properties) {
            if (!acceptsURL(url)) return null;
            return proxy(Connection.class, (obj, method, args) -> {
                switch (method.getName()) {
                    case "isClosed": return fechada;
                    case "prepareStatement": return preparar();
                    case "close": conexoesFechadas++; return null;
                    default: throw new UnsupportedOperationException("Connection." + method.getName());
                }
            });
        }

        private PreparedStatement preparar() {
            preparadas++;
            boolean[] encerrado = {false};
            return proxy(PreparedStatement.class, (obj, method, args) -> {
                switch (method.getName()) {
                    case "setInt": case "setString": ultimoParametro = args[1]; return null;
                    case "executeQuery":
                        if (falha.equals("execute")) throw new SQLException("Erro simulado na consulta");
                        return resultado();
                    case "executeUpdate":
                        if (falha.equals("execute")) throw new SQLException("Erro simulado na escrita");
                        atualizacoes++; return 1;
                    case "close": if (!encerrado[0]) { encerrado[0] = true; statementsFechados++; } return null;
                    default: throw new UnsupportedOperationException("PreparedStatement." + method.getName());
                }
            });
        }

        private ResultSet resultado() {
            resultados++;
            boolean[] lido = {false}, encerrado = {false};
            return proxy(ResultSet.class, (obj, method, args) -> {
                switch (method.getName()) {
                    case "next":
                        if (falha.equals("next")) throw new SQLException("Erro simulado na leitura");
                        boolean existe = !lido[0]; lido[0] = true; return existe;
                    case "getInt": return 7;
                    case "getString":
                        switch ((String) args[0]) {
                            case "Nome": return "Teste";
                            case "Email": return "teste@exemplo.invalid";
                            case "Senha": return "senha-sintetica";
                            default: throw new IllegalArgumentException("Coluna inesperada");
                        }
                    case "close": if (!encerrado[0]) { encerrado[0] = true; resultadosFechados++; } return null;
                    default: throw new UnsupportedOperationException("ResultSet." + method.getName());
                }
            });
        }

        void verificarRecursos() {
            exigir(preparadas == statementsFechados, "PreparedStatement permaneceu aberto");
            exigir(resultados == resultadosFechados, "ResultSet permaneceu aberto");
            exigir(conexoesFechadas == 0, "DAO fechou conexão pertencente ao DataSource");
        }

        private <T> T proxy(Class<T> tipo, InvocationHandler handler) {
            return tipo.cast(Proxy.newProxyInstance(VerificarDaousuario.class.getClassLoader(), new Class<?>[]{tipo}, handler));
        }
        @Override public boolean acceptsURL(String url) { return url != null && url.startsWith("jdbc:mysql:"); }
        @Override public DriverPropertyInfo[] getPropertyInfo(String url, Properties info) { return new DriverPropertyInfo[0]; }
        @Override public int getMajorVersion() { return 1; }
        @Override public int getMinorVersion() { return 0; }
        @Override public boolean jdbcCompliant() { return false; }
        @Override public Logger getParentLogger() { return Logger.getLogger("teste.dao"); }
    }
}
