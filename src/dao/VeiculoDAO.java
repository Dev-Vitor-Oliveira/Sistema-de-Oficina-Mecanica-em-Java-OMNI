package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jdbc.ConexaoMySQL;
import model.Veiculo;

public class VeiculoDAO {

    public int salvarVeiculo(Veiculo veiculo, int clienteId) throws Exception {
        // Abre a Conexão
        Connection conectar = null;
        PreparedStatement stmt = null;

        // Aqui ele Tenta executar 
        try {
            conectar = ConexaoMySQL.getConexao();

            // Se a conexão der errado (nula) ele mostra no terminal essa mensagem
            if (conectar == null) {
                // Mostra mensagem de erro se a conexão for nula
                throw new SQLException("Falha ao conectar ao banco de dados!");
            }

            // Desativa o autocommit para poder fazer alteração manualmente no commit e rollback
            conectar.setAutoCommit(false);

            // Insere dados na tabela Veiculo
            String sqlVeiculo = "INSERT INTO veiculo (placa, fabricante, modelo, anoModelo, cor, tipoCombustivel, quilometragem, cliente_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            stmt = conectar.prepareStatement(sqlVeiculo, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, veiculo.getPlaca());
            stmt.setString(2, veiculo.getFabricante());
            stmt.setString(3, veiculo.getModelo());
            stmt.setInt(4, veiculo.getAnoModelo());
            stmt.setString(5, veiculo.getCor());
            stmt.setString(6, veiculo.getTipoCombustivel());
            stmt.setString(7, veiculo.getQuilometragem());
            stmt.setInt(8, clienteId);

            // Faz o update de dados na tabela
            stmt.executeUpdate();

            // Gera um ID para o veiculo necessario para fazer a conexão com outras telas/tabelas
            int veiculoId = getGeneratedId(stmt);

            // Commit para confirmar as ações anteriroes
            conectar.commit();
            // não necessario mais mostra no terminal o id do veiculo
            System.out.println("Cadastro Veiculo ID! : " + veiculoId);

            return veiculoId;
        } catch (Exception erro) {

            // Se a conexão der certo mais algo dentro do try der errado ele pode fazer o rollback
            if (conectar != null) {
                try {
                    // o Rollback desfaz ações que tiverem erradas
                    conectar.rollback();
                } catch (Exception printErro) {
                    // em caso de erro no rollback printa no terminal o erro 
                    printErro.printStackTrace();
                }
            }
            throw erro;
            // fecha a conexão caso dando tudo certo anteriormente
        } finally {
            if (stmt != null)
                // fecha a conexao com o preparedStete
                stmt.close();
            if (conectar != null)
                // fecha a conexao com a conexao
                conectar.close();
        }
    }

    // Pega o id gerado no insert do banco de dados
    private int getGeneratedId(PreparedStatement stmt) throws SQLException {
        try (var resultado = stmt.getGeneratedKeys()) {
            if (resultado.next()) {
                return resultado.getInt(1);// Retorna o Id Gerado
            } else {
                throw new SQLException("Erro ao obter ID gerado!");
            }
        }
    }
}
