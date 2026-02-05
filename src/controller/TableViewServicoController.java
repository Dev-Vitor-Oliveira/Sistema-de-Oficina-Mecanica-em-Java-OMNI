package controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import model.ServicoCompleto;

public class TableViewServicoController implements Initializable {

    @FXML
    private BorderPane painelPrincipal;

    @FXML
    private AnchorPane backgroundTable;

    @FXML
    private Button btnVoltarTelaCadastro;

    @FXML
    private TableView<ServicoCompleto> tableView;

    @FXML
    private TableColumn<ServicoCompleto, Integer> clnId;

    @FXML
    private TableColumn<ServicoCompleto, String> clnNome;

    @FXML
    private TableColumn<ServicoCompleto, String> clnPlaca;

    @FXML
    private TableColumn<ServicoCompleto, String> clnModelo;

    @FXML
    private TableColumn<ServicoCompleto, String> clnTipoCombustivel;

    @FXML
    private TableColumn<ServicoCompleto, String> clnQuilometragem;

    @FXML
    private TableColumn<ServicoCompleto, String> clnTipoServico;

    @FXML
    private TableColumn<ServicoCompleto, LocalDate> clnDataAbertura;

    @FXML
    private TableColumn<ServicoCompleto, LocalDate> clnDataConclusao;

    @FXML
    private TableColumn<ServicoCompleto, String> clnPecasUtilizadas;

    @FXML
    private TableColumn<ServicoCompleto, String> clnObservacoes;

    @FXML
    private TableColumn<ServicoCompleto, Double> clnValorTotal;

    @SuppressWarnings("deprecation")
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        clnId.setCellValueFactory(new PropertyValueFactory<>("idOrdemDeServico"));
        clnNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        clnPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        clnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        clnTipoCombustivel.setCellValueFactory(new PropertyValueFactory<>("tipoCombustivel"));
        clnQuilometragem.setCellValueFactory(new PropertyValueFactory<>("quilometragem"));
        clnTipoServico.setCellValueFactory(new PropertyValueFactory<>("tipoServico"));
        clnDataAbertura.setCellValueFactory(new PropertyValueFactory<>("dataAbertura"));
        clnDataConclusao.setCellValueFactory(new PropertyValueFactory<>("dataConclusao"));
        clnPecasUtilizadas.setCellValueFactory(new PropertyValueFactory<>("pecasUtilizadas"));
        clnObservacoes.setCellValueFactory(new PropertyValueFactory<>("observacoes"));
        clnValorTotal.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));

        carregarDadosDoBanco();
    }

    private void carregarDadosDoBanco() {
        ObservableList<ServicoCompleto> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM vw_tabela_de_servicos";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/oficinadb", "root", "Codigo10");
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ServicoCompleto serComp = new ServicoCompleto(
                        rs.getInt("id_servico"),
                        rs.getString("cliente_nome"),
                        rs.getString("veiculo_placa"),
                        rs.getString("veiculo_modelo"),
                        rs.getString("veiculo_tipo_combustivel"),
                        rs.getString("veiculo_km"),
                        rs.getString("tipo_servico"),
                        rs.getDate("data_abertura") != null ? rs.getDate("data_abertura").toLocalDate() : null,
                        rs.getDate("data_conclusao") != null ? rs.getDate("data_conclusao").toLocalDate() : null,
                        rs.getString("pecas_utilizadas"),
                        rs.getString("observacoes"),
                        rs.getDouble("valor_total"));

                lista.add(serComp);
            }

            tableView.setItems(lista);

        } catch (SQLException erro) {
            erro.printStackTrace();
        }
    }

    public void setPainelPrincipal(BorderPane backgroundPane) {
        this.painelPrincipal = backgroundPane;
    }
}
