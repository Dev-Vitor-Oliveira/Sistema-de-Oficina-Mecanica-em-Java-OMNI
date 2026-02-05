package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jdbc.ConexaoMySQL;
import model.OrdemServico;

public class OrdemServicoDAO {

    public void salvarOrdemServico(OrdemServico ordemServico, int clienteId, int veiculoId) throws Exception {
        // Abrindo a conexão
        Connection conectar = null;
        PreparedStatement stmt = null;

        // Aqui ele tenta executar
        try {
            conectar = ConexaoMySQL.getConexao();

            // se a conexão for nula ele mostra no terminal que a conexão falhou
            if (conectar == null) {
                throw new SQLException("Falha ao conectar ao banco de dados!");
            }

            // aqui ele deixa eu mecher manualmente no commit e no rollback
            conectar.setAutoCommit(false);

            // Aqui é o Basico insere dados na tabela ordem_servico
            String sqlOrdem = "INSERT INTO ordem_servico (data_abertura, data_conclusao, tipo_servico, pecasUtilizadas, valor_total, observacoes, cliente_id, veiculo_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            stmt = conectar.prepareStatement(sqlOrdem, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setDate(1, java.sql.Date.valueOf(ordemServico.getDataAbertura()));
            stmt.setDate(2, java.sql.Date.valueOf(ordemServico.getDataConclusao()));
            stmt.setString(3, ordemServico.getTipoServico());
            stmt.setString(4, ordemServico.getPecasUtilizadas());
            stmt.setDouble(5, ordemServico.getValorTotal());
            stmt.setString(6, ordemServico.getObservacoes());
            stmt.setInt(7, clienteId);
            stmt.setInt(8, veiculoId);

            // Executa update na tabela
            stmt.executeUpdate();

            // Cria um id para servico necessario pois como são três telas/tabelas uma tem
            // que estar ligada na outra preciso dos ids para fazer a conexão umas nas outras
            int ordemServicoId = getGeneratedId(stmt);

            conectar.commit();
            // Aqui eu coloquei para mostrar o id no temrinal não precisa
            System.out.println("Cadastro Ordem De Serviço ID! :  " + ordemServicoId);

        } catch (SQLException erro) {
            if (conectar != null) {
                try {
                    // Rollback básico para desafazer a ação se der erro
                    conectar.rollback();
                } catch (SQLException erroRollback) {
                    // exibe erro do rollback no terminal
                    erroRollback.printStackTrace();
                }
            }
            throw erro;
            // fecha conexão
        } finally {
            if (stmt != null)
                // Fecha o preparedState
                stmt.close();
            if (conectar != null)
                // Fecha a conexao
                conectar.close();
        }
    }

    // Esse método pega o id que o banco gerou no inserte
    private int getGeneratedId(PreparedStatement stmt) throws SQLException {
        try (ResultSet resultado = stmt.getGeneratedKeys()) {
            if (resultado.next()) {
                return resultado.getInt(1); // retorna o id gerado
            } else {
                throw new SQLException("Erro ao obter ID gerado!");
            }
        }
    }
}
