package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jdbc.ConexaoMySQL;
import model.Cliente;

public class ClienteDAO {

    public int salvarCliente(Cliente cliente) throws Exception {
        // abre a conexão com o banco
        Connection conectar = null;
        PreparedStatement stmt = null;

        // tenta executar o que está dentro do try
        try {

            conectar = ConexaoMySQL.getConexao();
            // caso a conexão de errado (nula) ele mostra no terminal o erro
            if (conectar == null) {
                throw new SQLException("Falha ao conectar ao banco de dados!");
            }

            // Aqui desativa o autocommit para controlar manualmente os comando commit e
            // rollback
            conectar.setAutoCommit(false);

            String sqlCliente = "INSERT INTO cliente (nome, documento, telefone, telefone2, endereco) VALUES (?, ?, ?, ?, ?)";
            stmt = conectar.prepareStatement(sqlCliente, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getDocumento());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getTelefone2());
            stmt.setString(5, cliente.getEndereco());

            // Executa um atualização (insert) na tabela
            stmt.executeUpdate();

            // Gera um Id para o cliente
            int clienteId = getGeneratedId(stmt);

            // Confirma as ações anteriores
            conectar.commit();
            // Mostra no terminal o id que foi gerado
            System.out.println("Cadastro Usuário ID! : " + clienteId);

            return clienteId;

        } catch (Exception erro) {
            // No caso se a conexão der certo mais alguma coisa der errado no caminho ele
            // faz o rollback desfazendo ação
            if (conectar != null) {
                try {
                    // Desafaz a ação de cadastro
                    conectar.rollback();
                } catch (SQLException printErro) {
                    // mostra no terminal o erro que está dando
                    printErro.printStackTrace();
                }
            }
            throw erro;
            // Fecha conexão
        } finally {
            if (stmt != null)
                // Fecha o PreparedState
                stmt.close();
            if (conectar != null)
                // Fecha a conexão
                conectar.close();
        }
    }

    // Pega o Id gerado no banco pelo insert
    private int getGeneratedId(PreparedStatement stmt) throws SQLException {
        try (var resultado = stmt.getGeneratedKeys()) {
            if (resultado.next()) {
                return resultado.getInt(1); // Retora o Id gerado
            } else {
                // retorna o erro que ao obter o id gerado
                throw new SQLException("Erro ao obter ID gerado!");
            }
        }
    }
}
