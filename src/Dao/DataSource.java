

package Dao;
import java.sql.*;
import java.io.IOException;
import java.io.Reader;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import javax.swing.JOptionPane;


public class DataSource {
    private Connection connection;


    public DataSource() {
        try {
            connection = abrirConexao();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "ERRO na conexão: " + ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "ERRO geral: " + ex.getMessage());
        }
    }

    /**
     * Abre uma conexão independente, sem exibir diálogos na consulta de login.
     * @return conexão aberta com o banco configurado
     * @throws SQLException se não for possível conectar
     */
    public static Connection abrirConexao() throws SQLException {
        Properties configuracao = carregarConfiguracao();
        String hostname = valor(configuracao, "host", "localhost");
        String database = valor(configuracao, "name", "balanca_mas_nao_cai");
        String username = valor(configuracao, "user", null);
        String password = valor(configuracao, "password", null);
        if (username == null || username.isBlank() || password == null) {
            throw new SQLException("Configure db.user e db.password em database.properties, usando o arquivo de exemplo.");
        }
        int porta;
        try {
            porta = Integer.parseInt(valor(configuracao, "port", "3306"));
            if (porta < 1 || porta > 65535) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            throw new SQLException("A porta do banco deve ser um numero entre 1 e 65535.");
        }
        String url = "jdbc:mysql://" + hostname + ":" + porta + "/" + database
                   + "?useTimezone=true&serverTimezone=UTC"
                   + "&connectTimeout=5000&socketTimeout=5000";
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException ex) {
            // Mensagens do driver podem conter dados da configuracao privada.
            throw new SQLException("Nao foi possivel conectar ao banco configurado.",
                    ex.getSQLState(), ex.getErrorCode());
        }
    }

    private static String valor(Properties configuracao, String nome, String padrao) {
        return System.getProperty("balanca.db." + nome, configuracao.getProperty("db." + nome, padrao));
    }

    private static Properties carregarConfiguracao() throws SQLException {
        Properties configuracao = new Properties();
        boolean somentePropriedades = true;
        for (String nome : new String[]{"host", "port", "name", "user", "password"}) {
            somentePropriedades &= System.getProperty("balanca.db." + nome) != null;
        }
        // Permite verificacoes isoladas e configuracao completa por propriedades da JVM.
        if (somentePropriedades) return configuracao;

        String caminhoExplicito = System.getProperty("balanca.db.config");
        try {
            Path arquivo = caminhoExplicito != null && !caminhoExplicito.isBlank()
                    ? Paths.get(caminhoExplicito) : localizarConfiguracao();
            if (arquivo != null) {
                try (Reader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
                    configuracao.load(leitor);
                }
            }
            return configuracao;
        } catch (IOException | IllegalArgumentException | URISyntaxException ex) {
            throw new SQLException("Nao foi possivel ler database.properties. Confira o arquivo de configuracao local.");
        }
    }

    private static Path localizarConfiguracao() throws URISyntaxException {
        Path atual = Paths.get("database.properties").toAbsolutePath();
        if (Files.isRegularFile(atual)) return atual;

        Path origem = Paths.get(DataSource.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        boolean classes = Files.isDirectory(origem);
        Path pasta = classes ? origem : origem.getParent();
        // JAR: dist e raiz do projeto. Classes: build/classes, build e raiz.
        int limite = classes ? 3 : 2;
        for (int nivel = 0; pasta != null && nivel < limite; nivel++, pasta = pasta.getParent()) {
            Path candidato = pasta.resolve("database.properties");
            if (Files.isRegularFile(candidato)) return candidato;
        }
        return null;
    }


    public Connection getConnection() {
        return this.connection;
    }


    // UM único método de fechar, com nome claro
    public void closeDataSource() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "ERRO ao desconectar: " + ex.getMessage());
        }
    }
}
