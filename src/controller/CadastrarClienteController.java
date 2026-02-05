package controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import model.SalvarDadosFormulario;

public class CadastrarClienteController {

    @FXML
    private BorderPane painelPrincipal;

    public void setPainelPrincipal(BorderPane painelPrincipal) {
        this.painelPrincipal = painelPrincipal;
    }

    @FXML
    private AnchorPane conteinerPainel;

    @FXML
    private VBox conteudoCentral;

    @FXML
    private VBox conteinerCard;

    @FXML
    private Label lblCliente;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtDocumento;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtTelefone2;

    @FXML
    private TextField txtEndereco;

    @FXML
    private Button btnAvancarParaVeiculo;

    @FXML
    public void initialize() {
        txtNome.setText(SalvarDadosFormulario.cliente.getNome());
        txtDocumento.setText(SalvarDadosFormulario.cliente.getDocumento());
        txtTelefone.setText(SalvarDadosFormulario.cliente.getTelefone());
        txtTelefone2.setText(SalvarDadosFormulario.cliente.getTelefone2());
        txtEndereco.setText(SalvarDadosFormulario.cliente.getEndereco());
    }

    public void SalvarDadosFormulario() {
        SalvarDadosFormulario.cliente.setNome(txtNome.getText());
        SalvarDadosFormulario.cliente.setDocumento(txtDocumento.getText());
        SalvarDadosFormulario.cliente.setTelefone(txtTelefone.getText());
        SalvarDadosFormulario.cliente.setTelefone2(txtTelefone2.getText());
        SalvarDadosFormulario.cliente.setEndereco(txtEndereco.getText());
    }

    @FXML
    private void avancarParaVeiculo(ActionEvent event) throws IOException {
        SalvarDadosFormulario();

        // Carrega a tela veículo
        AnchorPane telaVeiculo = FXMLLoader.load(getClass().getResource("/view/cadastro_veiculo.fxml"));

        // Pega o BorderPane principal da cena, que é o backgroundPane do menu
        BorderPane root = (BorderPane) ((Node) event.getSource()).getScene().lookup("#backgroundPane");
        root.setCenter(telaVeiculo);

    }
}
