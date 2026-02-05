package controller;

import java.io.IOException;

import com.jfoenix.controls.JFXButton;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.SalvarDadosFormulario;

public class MenuController extends SalvarDadosFormulario {

    @FXML
    private BorderPane backgroundPane;

    @FXML
    private JFXButton btnCadastroServico;

    @FXML
    private JFXButton btnTabelaCliente;

    @FXML
    private JFXButton btnTabelaServiço;

    @FXML
    private JFXButton btnTabelaVeiculo;

    @FXML
    private AnchorPane hboxLeft;

    @FXML
    private AnchorPane topBand;

    @FXML
    private VBox vboxMenu;

    @FXML
    void mudarTelaCadastro(ActionEvent event) throws Exception {
        try {
            SalvarDadosFormulario.limparTudo();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/cadastro_cliente.fxml"));
            AnchorPane clienteTela = loader.load();

            CadastrarClienteController controller = loader.getController();
            controller.setPainelPrincipal(backgroundPane);

            backgroundPane.setCenter(clienteTela);
        } catch (IOException erro) {
            erro.printStackTrace();
        }
    }

    @FXML
    void mostrarTabelaServicos(ActionEvent event) {
        
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/table_view_servico.fxml"));
            AnchorPane tabelaServico = loader.load();

            TableViewServicoController controller = loader.getController();
            controller.setPainelPrincipal(backgroundPane);

            backgroundPane.setCenter(tabelaServico);
        } catch (IOException erro) {
            erro.printStackTrace();
        }

    }

    @FXML
    void mostrarTabelaClientes(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/table_view_cliente.fxml"));
            AnchorPane tabelaCliente = loader.load();

            TableViewClienteController controller = loader.getController();
            controller.setPainelPrincipal(backgroundPane);
            

            backgroundPane.setCenter(tabelaCliente);
        } catch (IOException erro) {
            erro.printStackTrace();
        }

    }

    @FXML
    void mostrarTabelaVeiculo(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/table_view_veiculo.fxml"));
            AnchorPane tabelaVeiculo = loader.load();

            TableViewVeiculoController controller = loader.getController();
            controller.setPainelPrincipal(backgroundPane);

            backgroundPane.setCenter(tabelaVeiculo);
        } catch (IOException erro) {
            erro.printStackTrace();
        }

    }

    @FXML
    void sairDoSistema(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/telaInicio.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
