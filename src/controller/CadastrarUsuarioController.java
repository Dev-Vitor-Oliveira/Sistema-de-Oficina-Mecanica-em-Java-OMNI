package controller;

import dao.UsuarioDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.MostrarMensagem;
import model.SistemaCadastroUser;

public class CadastrarUsuarioController implements MostrarMensagem {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private Label lblCliente;

    @FXML
    private Label lblUsuario;

    @FXML
    private Label lblSenha;

    @FXML
    private Button btnCadastrar;

    @FXML
    private void cadastrarUsuario(ActionEvent event) throws Exception {

        try {
            // se algum dos campos não estiver preenchido ele não deixa cadastrar
            if (txtUsuario.getText().isEmpty() || txtSenha.getText().isEmpty()) {
                String mensagem = "CAMPO NÃO PREENCHIDO!";
                Alert alert = new Alert(AlertType.WARNING);
                alert.setTitle("NÃO É POSSÍVEL CADASTRAR");
                alert.setHeaderText(null);
                alert.setContentText(mensagem);
                alert.showAndWait();
            } else {
                // Criar o objeto (usuario)
                SistemaCadastroUser newUser = new SistemaCadastroUser();
                newUser.setUsuario(txtUsuario.getText());
                newUser.setSenha(txtSenha.getText());

                // Limpar os campos para não se auto preecher quando voltar
                txtUsuario.clear();
                txtSenha.clear();

                // Adicionar o usuário ao banco de dados
                UsuarioDAO dao = new UsuarioDAO();
                dao.adicionaUsuario(newUser);

                // mostra mensagem de usuario cadastrado
                cadastroRealizado();

                // retorna para a janela de login
                Parent root = FXMLLoader.load(getClass().getResource("/view/telaInicio.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();

            }
            // mostra erro no terminal e tela de erro pro usuário
        } catch (Exception erroCadastro) {
            erroCadastro.printStackTrace();

            erroNoCadastro();
        }

    }

    // métodos da interface 
    @Override
    public String cadastroRealizado() {

        String mensagem = "USUÁRIO CADASTRADO COM SUCESSO!";
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Cadastro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
        return mensagem;

    }

    @Override
    public String erroNoCadastro() {
        String mensagem = "ERRO NÃO FOI POSSIVEL CADASTRAR O USUÁRIO";
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("ERRO NO CADASTRO");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
        return mensagem;
    }

}
