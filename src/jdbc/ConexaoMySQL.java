package jdbc;

import java.sql.Connection;
import java.sql.SQLException;

import com.mysql.cj.jdbc.MysqlDataSource;

public class ConexaoMySQL {

    // Atributos Estáticos (configuração do MySQL)
    private static Connection conexao;
    private static String host = "localhost";
    private static String database = "oficinadb";
    private static String login = "root";
    private static String senha = "Codigo10";

    public static Connection getConexao() {

        try {
            MysqlDataSource db = new MysqlDataSource();
            db.setServerName(host);
            db.setDatabaseName(database);
            db.setUser(login);
            db.setPassword(senha);
            db.setConnectTimeout(2000);

            conexao = db.getConnection();

            System.out.println("CONECTADO AO BANCO MYSQL");

            return conexao;

        } catch (SQLException erro) {
            System.out.println("FALHA NA CONEXÃO:\n" + erro.getMessage());
            return null;
        }
    }

}
