
package Dao;

import javax.swing.JOptionPane;
import java.sql.*;
import java.util.ArrayList;
import model.usuarios;

public class Daousuario {

    private final DataSource dataSource;

    public Daousuario(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Valida as credenciais existentes na tabela usuarios.
     * @param email e-mail informado no login
     * @param senha senha informada, respeitando maiúsculas e espaços
     * @return usuário autenticado, sem senha, ou null quando o acesso é negado
     * @throws SQLException se ocorrer uma falha na conexão ou na consulta
     */
    public static usuarios autenticar(String email, char[] senha) throws SQLException {
        if (email == null || email.trim().isEmpty() || senha == null || senha.length == 0) {
            return null;
        }

        String SQL = "SELECT idUsuario, Nome, Email, Senha FROM usuarios WHERE Email = ?";
        try (Connection conexao = Dao.DataSource.abrirConexao();
             PreparedStatement ps = conexao.prepareStatement(SQL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                // O cadastro original armazena Senha em texto simples. A comparação
                // Java mantém maiúsculas e espaços, independentemente da collation SQL.
                String senhaInformada = new String(senha);
                while (rs.next()) {
                    if (senhaInformada.equals(rs.getString("Senha"))) {
                        usuarios usuario = new usuarios();
                        usuario.setIdUsuario(rs.getInt("idUsuario"));
                        usuario.setNome(rs.getString("Nome"));
                        usuario.setEmail(rs.getString("Email"));
                        // Não transportar a senha do banco para a sessão da interface.
                        return usuario;
                    }
                }
                return null;
            }
        }
    }

    private Connection obterConexao() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("Fonte de dados não informada.");
        }
        Connection conexao = dataSource.getConnection();
        if (conexao == null || conexao.isClosed()) {
            throw new SQLException("Conexão com o banco indisponível. Verifique o servidor e tente novamente.");
        }
        return conexao;
    }

    public ArrayList<usuarios> consulta() {
        String SQL = "SELECT * FROM usuarios";

        try (PreparedStatement ps = obterConexao().prepareStatement(SQL);
             ResultSet rs = ps.executeQuery()) {

            ArrayList<usuarios> lista = new ArrayList<>();

            while (rs.next()) {
                usuarios prod = new usuarios();

                prod.setIdUsuario(rs.getInt("idUsuario"));
                prod.setNome(rs.getString("Nome"));
                prod.setEmail(rs.getString("Email"));
                prod.setSenha(rs.getString("Senha"));

                lista.add(prod);
            }

            return lista;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "ERRO ao consultar: " + ex.getMessage());
            return null;
        }
    }

    public void incluir(usuarios prod) {
        String SQL = "INSERT INTO usuarios "
                   + "(idUsuario, Nome, Email, Senha) "
                   + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = obterConexao().prepareStatement(SQL)) {

            ps.setInt(1, prod.getIdUsuario());
            ps.setString(2, prod.getNome());
            ps.setString(3, prod.getEmail());
            ps.setString(4, prod.getSenha());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Salvo com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage());
        }
    }

    public void alterar(usuarios prod) {
        String SQL = "UPDATE usuarios "
                   + "SET Nome=?, Email=?, Senha=? "
                   + "WHERE idUsuario=?";

        try (PreparedStatement ps = obterConexao().prepareStatement(SQL)) {

            ps.setString(1, prod.getNome());
            ps.setString(2, prod.getEmail());
            ps.setString(3, prod.getSenha());
            ps.setInt(4, prod.getIdUsuario());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Alterado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar: " + ex.getMessage());
        }
    }

    public void excluir(int codigo) {
        String SQL = "DELETE FROM usuarios WHERE idUsuario=?";

        try (PreparedStatement ps = obterConexao().prepareStatement(SQL)) {
            ps.setInt(1, codigo);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Excluído com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + ex.getMessage());
        }
    }

    public ArrayList<usuarios> seleciona(String descricao) {
        String SQL = "SELECT * FROM usuarios WHERE Nome LIKE ?";

        try (PreparedStatement ps = obterConexao().prepareStatement(SQL)) {
            ps.setString(1, "%" + descricao + "%");
            try (ResultSet rs = ps.executeQuery()) {

                ArrayList<usuarios> lista = new ArrayList<>();

                while (rs.next()) {
                    usuarios prod = new usuarios();

                    prod.setIdUsuario(rs.getInt("idUsuario"));
                    prod.setNome(rs.getString("Nome"));
                    prod.setEmail(rs.getString("Email"));
                    prod.setSenha(rs.getString("Senha"));

                    lista.add(prod);
                }

                return lista;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "ERRO ao consultar: " + ex.getMessage());
            return null;
        }
    }
}
