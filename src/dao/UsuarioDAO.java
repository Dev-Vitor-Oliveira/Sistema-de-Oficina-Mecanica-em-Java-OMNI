package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import jdbc.ConexaoMySQL;
import model.SistemaCadastroUser;

public class UsuarioDAO {
    private Connection connection;

    public UsuarioDAO() {

        this.connection = ConexaoMySQL.getConexao();
    }

    // insere os dados no banco, não foi usado autocommit(false) pois está muito simples 
    public void adicionaUsuario(SistemaCadastroUser usuario) throws Exception {
        String sql = "INSERT INTO usuarios(nome, senha) VALUES (?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getSenha());
            // executa a atualização no banco de dados
            stmt.executeUpdate();
            // fecha a conexão
            stmt.close();
        } catch (Exception cadastroErro) {
            cadastroErro.printStackTrace();
        }

    }
}
