import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Exercita o login e a navegação reais usando um JDBC simulado somente neste teste. */
public class VerificarTelas {
    private static final String EMAIL = "teste@exemplo.invalid";
    private static final String SENHA = " SeNhA123 ";
    private static final String INVALIDOS = "E-mail ou senha inválidos.";
    private static final String INDISPONIVEL = "Não foi possível conectar ao banco. Tente novamente.";
    private static final BancoSimulado BANCO = new BancoSimulado();
    private static view.JFlogin janela;
    private static int caminhos;
    private static int tentativas;

    public static void main(String[] args) throws Exception {
        // Configuracao sintetica: este teste nao depende do arquivo privado do banco.
        System.setProperty("balanca.db.host", "localhost");
        System.setProperty("balanca.db.port", "3306");
        System.setProperty("balanca.db.name", "banco_simulado");
        System.setProperty("balanca.db.user", "usuario_simulado");
        System.setProperty("balanca.db.password", "senha_simulada");
        // Isola o processo de teste: nenhum driver de rede permanece registrado.
        Class.forName("com.mysql.cj.jdbc.Driver");
        List<Driver> driversOriginais = Collections.list(DriverManager.getDrivers());
        for (Driver driver : driversOriginais) DriverManager.deregisterDriver(driver);
        DriverManager.registerDriver(BANCO);
        try {
            edt(() -> {
                janela = new view.JFlogin();
                janela.addNotify();
                janela.setSize(janela.getMinimumSize());
                janela.validate();
                salvar(janela.getContentPane(), "inicio");
                exigir(campo("lEmail", JTextField.class).isEnabled(), "E-mail desabilitado");
                exigir(campo("lSenha", JPasswordField.class).isEnabled(), "Senha desabilitada");
                verificarSemSessao();
                verificarBloqueioDireto();
                return null;
            });
            int acessos = BANCO.tentativasConexao.get();
            tentar("", "", "Informe o e-mail e a senha.", false);
            tentar("   ", SENHA, "Informe o e-mail e a senha.", false);
            tentar(EMAIL, "", "Informe o e-mail e a senha.", false);
            exigir(BANCO.tentativasConexao.get() == acessos, "Campos vazios acessaram o banco");
            tentar(EMAIL, "incorreta", INVALIDOS, false);
            tentar(EMAIL, " senha123 ", INVALIDOS, false);
            tentar(EMAIL, SENHA.trim(), INVALIDOS, false);
            tentar("ausente@exemplo.invalid", SENHA, INVALIDOS, false);
            tentar("' OR '1'='1", SENHA, INVALIDOS, false);
            BANCO.falha = "conexao";
            tentar(EMAIL, SENHA, INDISPONIVEL, false);
            BANCO.falha = "consulta";
            tentar(EMAIL, SENHA, INDISPONIVEL, false);
            BANCO.falha = "resultado";
            tentar(EMAIL, SENHA, INDISPONIVEL, false);
            BANCO.falha = "";
            tentar("  " + EMAIL + "  ", SENHA, null, true);
            edt(() -> {
                verificarNavegacao();
                botao(atual(desktop()), "Sair").doClick();
                verificarSaida();
                verificarBloqueioDireto();
                return null;
            });
            tentar(EMAIL, "errada-apos-sair", INVALIDOS, false);
            tentar(EMAIL, SENHA, null, true);
            edt(() -> {
                atual(desktop()).doDefaultCloseAction();
                verificarSaida();
                return null;
            });
            BANCO.verificarFechamentos();
            System.out.println("OK: " + tentativas + " tentativas de login; credenciais, falhas JDBC, logout e bloqueio sem sessão.");
            System.out.println("OK: 6 módulos, " + caminhos + " caminhos; recursos JDBC fechados; nenhum acesso ao banco real.");
        } finally {
            if (janela != null) edt(() -> { janela.dispose(); return null; });
            DriverManager.deregisterDriver(BANCO);
            for (Driver driver : driversOriginais) DriverManager.registerDriver(driver);
        }
    }

    private static void tentar(String email, String senha, String mensagem, boolean sucesso) throws Exception {
        edt(() -> {
            campo("lEmail", JTextField.class).setText(email);
            campo("lSenha", JPasswordField.class).setText(senha);
            campo("jButton1", JButton.class).doClick();
            return null;
        });
        long limite = System.nanoTime() + 10_000_000_000L;
        while (!edt(() -> campo("jButton1", JButton.class).isEnabled())) {
            exigir(System.nanoTime() < limite, "Login não terminou em dez segundos");
            Thread.sleep(20);
        }
        edt(() -> {
            if (sucesso) {
                exigir(campo("usuarioAutenticado", model.usuarios.class) != null, "Login válido não criou sessão");
                exigir(campo("usuarioAutenticado", model.usuarios.class).getSenha() == null, "A sessão reteve a senha do banco");
                exigir(atual(desktop()) instanceof view.menuFinal, "Login válido não abriu o menu");
                exigir(campo("lSenha", JPasswordField.class).getPassword().length == 0, "Senha não foi limpa");
            } else {
                verificarSemSessao();
                exigir(mensagem.equals(campo("jLabelMensagem", JLabel.class).getText()),
                        "Mensagem de login inesperada: " + campo("jLabelMensagem", JLabel.class).getText());
            }
            return null;
        });
        BANCO.verificarFechamentos();
        tentativas++;
    }

    private static void verificarSemSessao() throws Exception {
        exigir(campo("usuarioAutenticado", model.usuarios.class) == null, "Sessão criada sem credenciais válidas");
        exigir(desktop().getAllFrames().length == 0, "Tela interna aberta sem sessão");
        exigir(campo("jButton1", JButton.class).getParent().isVisible(), "Login oculto sem sessão");
    }

    private static void verificarSaida() throws Exception {
        verificarSemSessao();
        exigir(campo("lEmail", JTextField.class).getText().isEmpty(), "E-mail persistiu após sair");
        exigir(campo("lSenha", JPasswordField.class).getPassword().length == 0, "Senha persistiu após sair");
    }

    private static void verificarBloqueioDireto() throws Exception {
        JInternalFrame origem = new JInternalFrame();
        desktop().add(origem);
        boolean[] criou = {false};
        try {
            try {
                view.JFlogin.abrirTela(origem, () -> { criou[0] = true; return new view.obras(); });
            } catch (IllegalStateException esperado) {
                // A navegação sem sessão pode negar explicitamente com exceção.
            }
            exigir(!criou[0], "A navegação criou uma tela sem sessão");
        } finally {
            desktop().remove(origem);
            origem.dispose();
        }
        verificarSemSessao();
    }

    private static void verificarNavegacao() throws Exception {
        janela.validate();
        JDesktopPane desktop = desktop();
        JInternalFrame menu = atual(desktop);
        salvar(janela.getContentPane(), "menu");
        for (String modulo : new String[]{"Obras", "Fases", "Orçamento", "Engenheiros", "Usuários", "Funções"}) {
            botao(menu, modulo).doClick();
            JInternalFrame telaModulo = atual(desktop);
            exigir(telaModulo != menu && !menu.isVisible(), "Módulo não abriu: " + modulo);
            for (String acao : new String[]{"Incluir", "Consultar", "Alterar", "Excluir"}) {
                botao(telaModulo, acao).doClick();
                janela.validate();
                JInternalFrame formulario = atual(desktop);
                exigir(formulario != telaModulo && !telaModulo.isVisible(), "Formulário não abriu: " + modulo + "/" + acao);
                exigir(formulario.getWidth() <= desktop.getWidth(), "Tela excede a largura disponível");
                exigir(formulario.getHeight() <= desktop.getHeight(), "Tela excede a altura disponível");
                salvar(janela.getContentPane(), formulario.getClass().getSimpleName());
                botao(formulario, "Voltar").doClick();
                exigir(atual(desktop) == telaModulo, "Voltar não restaurou o módulo");
                exigir(desktop.getAllFrames().length == 2, "Formulário fechado permaneceu no desktop");
                caminhos++;
            }
            telaModulo.doDefaultCloseAction();
            exigir(atual(desktop) == menu, "Fechar módulo não restaurou o menu");
            exigir(desktop.getAllFrames().length == 1, "Módulo fechado permaneceu no desktop");
        }
    }

    private static JDesktopPane desktop() throws Exception { return campo("jDesktopPane1", JDesktopPane.class); }

    private static <T> T campo(String nome, Class<T> tipo) throws Exception {
        Field campo = view.JFlogin.class.getDeclaredField(nome);
        campo.setAccessible(true);
        return tipo.cast(campo.get(janela));
    }

    private static <T> T edt(Callable<T> acao) throws Exception {
        AtomicReference<T> resultado = new AtomicReference<>();
        AtomicReference<Throwable> erro = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> {
            try { resultado.set(acao.call()); } catch (Throwable ex) { erro.set(ex); }
        });
        if (erro.get() instanceof Exception) throw (Exception) erro.get();
        if (erro.get() != null) throw new AssertionError(erro.get());
        return resultado.get();
    }

    private static JInternalFrame atual(JDesktopPane desktop) {
        List<JInternalFrame> visiveis = new ArrayList<>();
        for (JInternalFrame tela : desktop.getAllFrames()) if (tela.isVisible()) visiveis.add(tela);
        exigir(visiveis.size() == 1, "Esperada uma tela visível; encontradas: " + visiveis.size());
        return visiveis.get(0);
    }

    private static JButton botao(Container raiz, String texto) {
        JButton resultado = procurarBotao(raiz, texto);
        exigir(resultado != null, "Botão não encontrado: " + texto);
        return resultado;
    }

    private static JButton procurarBotao(Container raiz, String texto) {
        for (Component componente : raiz.getComponents()) {
            if (componente instanceof JButton && texto.equals(((JButton) componente).getText())) return (JButton) componente;
            if (componente instanceof Container) {
                JButton resultado = procurarBotao((Container) componente, texto);
                if (resultado != null) return resultado;
            }
        }
        return null;
    }

    private static void salvar(Container componente, String nome) throws Exception {
        BufferedImage imagem = new BufferedImage(componente.getWidth(), componente.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = imagem.createGraphics();
        componente.printAll(graphics);
        graphics.dispose();
        File pasta = new File("build/previas");
        pasta.mkdirs();
        ImageIO.write(imagem, "png", new File(pasta, nome + ".png"));
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new IllegalStateException(mensagem);
    }

    /** Implementação JDBC estrita, com dados sintéticos e contagem de recursos. */
    private static class BancoSimulado implements Driver {
        volatile String falha = "";
        final AtomicInteger tentativasConexao = new AtomicInteger();
        final AtomicInteger conexoes = new AtomicInteger();
        final AtomicInteger conexoesFechadas = new AtomicInteger();
        final AtomicInteger consultas = new AtomicInteger();
        final AtomicInteger consultasFechadas = new AtomicInteger();
        final AtomicInteger resultados = new AtomicInteger();
        final AtomicInteger resultadosFechados = new AtomicInteger();

        @Override public Connection connect(String url, Properties propriedades) throws SQLException {
            exigir(!SwingUtilities.isEventDispatchThread(), "JDBC executado na thread da interface");
            exigir(acceptsURL(url), "URL inesperada no teste");
            tentativasConexao.incrementAndGet();
            if (falha.equals("conexao")) throw new SQLException("Detalhe interno simulado de conexão");
            conexoes.incrementAndGet();
            boolean[] fechada = {false};
            return proxy(Connection.class, (objeto, metodo, argumentos) -> {
                switch (metodo.getName()) {
                    case "prepareStatement": return preparar((String) argumentos[0]);
                    case "close": if (!fechada[0]) { fechada[0] = true; conexoesFechadas.incrementAndGet(); } return null;
                    case "isClosed": return fechada[0];
                    default: throw new UnsupportedOperationException("Connection." + metodo.getName());
                }
            });
        }

        private PreparedStatement preparar(String sql) {
            exigir(sql.replaceAll("\\s+", " ").trim().equalsIgnoreCase(
                    "SELECT idUsuario, Nome, Email, Senha FROM usuarios WHERE Email = ?"),
                    "Login deve consultar por parâmetro, sem concatenar credenciais ao SQL");
            consultas.incrementAndGet();
            String[] email = {null};
            boolean[] fechada = {false};
            return proxy(PreparedStatement.class, (objeto, metodo, argumentos) -> {
                switch (metodo.getName()) {
                    case "setString": exigir(((Integer) argumentos[0]) == 1, "Parâmetro de e-mail inesperado"); email[0] = (String) argumentos[1]; return null;
                    case "executeQuery":
                        if (falha.equals("consulta")) throw new SQLException("Detalhe interno simulado de consulta");
                        return resultado(email[0]);
                    case "close": if (!fechada[0]) { fechada[0] = true; consultasFechadas.incrementAndGet(); } return null;
                    default: throw new UnsupportedOperationException("PreparedStatement." + metodo.getName());
                }
            });
        }

        private ResultSet resultado(String email) {
            resultados.incrementAndGet();
            boolean[] lido = {false};
            boolean[] fechado = {false};
            return proxy(ResultSet.class, (objeto, metodo, argumentos) -> {
                switch (metodo.getName()) {
                    case "next":
                        if (falha.equals("resultado")) throw new SQLException("Detalhe interno simulado de leitura");
                        boolean existe = !lido[0] && EMAIL.equals(email);
                        lido[0] = true;
                        return existe;
                    case "getString":
                        switch ((String) argumentos[0]) {
                            case "Senha": return SENHA;
                            case "Email": return EMAIL;
                            case "Nome": return "Usuário de teste";
                            default: throw new IllegalArgumentException("Coluna inesperada");
                        }
                    case "getInt": exigir("idUsuario".equals(argumentos[0]), "Coluna inesperada"); return 7;
                    case "close": if (!fechado[0]) { fechado[0] = true; resultadosFechados.incrementAndGet(); } return null;
                    default: throw new UnsupportedOperationException("ResultSet." + metodo.getName());
                }
            });
        }

        void verificarFechamentos() {
            exigir(conexoes.get() == conexoesFechadas.get(), "Conexão JDBC não foi fechada");
            exigir(consultas.get() == consultasFechadas.get(), "PreparedStatement não foi fechado");
            exigir(resultados.get() == resultadosFechados.get(), "ResultSet não foi fechado");
        }

        private <T> T proxy(Class<T> tipo, InvocationHandler handler) {
            return tipo.cast(Proxy.newProxyInstance(VerificarTelas.class.getClassLoader(), new Class<?>[]{tipo}, handler));
        }

        @Override public boolean acceptsURL(String url) { return url != null && url.startsWith("jdbc:mysql:"); }
        @Override public DriverPropertyInfo[] getPropertyInfo(String url, Properties info) { return new DriverPropertyInfo[0]; }
        @Override public int getMajorVersion() { return 1; }
        @Override public int getMinorVersion() { return 0; }
        @Override public boolean jdbcCompliant() { return false; }
        @Override public Logger getParentLogger() { return Logger.getLogger("teste.local"); }
    }
}
