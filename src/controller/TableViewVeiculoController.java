package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import model.Veiculo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TableViewVeiculoController {

    @FXML
    private BorderPane painelPrincipal;

    @FXML
    private AnchorPane backgroundTable;

    @FXML
    private TableView<Veiculo> tableView;

    @FXML
    private TableColumn<Veiculo, Integer> clnId;

    @FXML
    private TableColumn<Veiculo, String> clnPlaca;

    @FXML
    private TableColumn<Veiculo, String> clnFabricante;

    @FXML
    private TableColumn<Veiculo, String> clnModelo;

    @FXML
    private TableColumn<Veiculo, Integer> clnAnoModelo;

    @FXML
    private TableColumn<Veiculo, String> clnCor;

    @FXML
    private TableColumn<Veiculo, String> clnTipoCombustivel;

    @FXML
    private TableColumn<Veiculo, String> clnQuilometragem;

    @SuppressWarnings("deprecation")
    @FXML
    public void initialize() {
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        clnId.setCellValueFactory(new PropertyValueFactory<>("id_veiculo"));
        clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        clnFabricante.setCellValueFactory(new PropertyValueFactory<>("fabricante"));
        clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        clnAnoModelo.setCellValueFactory(new PropertyValueFactory<>("anoModelo"));
        clnCor.setCellValueFactory(new PropertyValueFactory<>("cor"));
        clnTipoCombustivel.setCellValueFactory(new PropertyValueFactory<>("tipoCombustivel"));
        clnQuilometragem.setCellValueFactory(new PropertyValueFactory<>("quilometragem"));

        tableView.setItems(buscarVeiculosDoBanco());
    }

    private ObservableList<Veiculo> buscarVeiculosDoBanco() {
        ObservableList<Veiculo> veiculos = FXCollections.observableArrayList();

        String url = "jdbc:mysql://localhost:3306/oficinadb";
        String user = "root";
        String password = "Codigo10";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "SELECT * FROM veiculo";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Veiculo vei = new Veiculo(
                        rs.getInt("id_veiculo"),
                        rs.getString("placa"),
                        rs.getString("fabricante"),
                        rs.getString("modelo"),
                        rs.getInt("anoModelo"),
                        rs.getString("cor"),
                        rs.getString("tipoCombustivel"),
                        rs.getString("quilometragem"));
                veiculos.add(vei);
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return veiculos;
    }

    public void setPainelPrincipal(BorderPane backgroundPane) {
        this.painelPrincipal = backgroundPane;
    }
}
