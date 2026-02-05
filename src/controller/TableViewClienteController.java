package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import model.Cliente;

public class TableViewClienteController {

    @FXML
    private BorderPane painelPrincipal;

    @FXML
    private AnchorPane backgroundTable;

    @FXML
    private Button btnVoltarTelaCadastro;

    @FXML
    private TableView<Cliente> tableView;

    @FXML
    private TableColumn<Cliente, Integer> clnId;

    @FXML
    private TableColumn<Cliente, String> clnNome;

    @FXML
    private TableColumn<Cliente, String> clnDocumento;

    @FXML
    private TableColumn<Cliente, String> clnTelefone;

    @FXML
    private TableColumn<Cliente, String> clnTelefone2;

    @FXML
    private TableColumn<Cliente, String> clnEndereco;

    public void setPainelPrincipal(BorderPane backgroundPane) {
        this.painelPrincipal = backgroundPane;
    }

    private ObservableList<Cliente> buscarClientesDoBanco() {
        ObservableList<Cliente> clientes = FXCollections.observableArrayList();

        String url = "jdbc:mysql://localhost:3306/oficinadb";
        String user = "root";
        String password = "Codigo10";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "SELECT * FROM cliente";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nome"),
                        rs.getString("documento"),
                        rs.getString("telefone"),
                        rs.getString("telefone2"),
                        rs.getString("endereco"));
                clientes.add(cliente);
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return clientes;
    }

    @SuppressWarnings("deprecation")
    @FXML
    public void initialize() {
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        clnId.setCellValueFactory(new PropertyValueFactory<>("id_cliente"));
        clnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        clnDocumento.setCellValueFactory(new PropertyValueFactory<>("documento"));
        clnTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        clnTelefone2.setCellValueFactory(new PropertyValueFactory<>("telefone2"));
        clnEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));

        tableView.setItems(buscarClientesDoBanco());
    }

}
