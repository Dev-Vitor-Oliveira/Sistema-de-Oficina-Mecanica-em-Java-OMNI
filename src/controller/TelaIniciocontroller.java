package controller;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

public class TelaIniciocontroller {

    @FXML
    private Label lblUsuario;
    @FXML
    private TextField txtUsuario;
    @FXML
    private Label lblSenha;
    @FXML
    private PasswordField txtSenha;
    @FXML
    private MediaView mediaView;

    private MediaPlayer mediaPlayer;

    @FXML
    public void initialize() {
        URL videoURL = getClass().getResource("/resources/videos/Background_TelaInicio.mp4");

        if (videoURL == null) {
            System.out.println("⚠️ Erro: vídeo não encontrado.");
            return;
        }

        String videoPath = videoURL.toExternalForm();
        Media media = new Media(videoPath);
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaView.setMediaPlayer(mediaPlayer);

        // Ajustar tamanho do vídeo ao tamanho da janela
        mediaView.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                mediaView.fitWidthProperty().bind(newScene.widthProperty());
                mediaView.fitHeightProperty().bind(newScene.heightProperty());
            }
        });

        mediaPlayer.play();
    }

    @FXML
    private void entrar(ActionEvent event) throws IOException {
        String sqlUsuarios = "SELECT * FROM usuarios WHERE nome = ? AND senha = ?";

        try (Connection conUser = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/oficinadb", "root", "Codigo10");
                PreparedStatement stmt = conUser.prepareStatement(sqlUsuarios)) {

            stmt.setString(1, txtUsuario.getText());
            stmt.setString(2, txtSenha.getText());
            ResultSet resultado = stmt.executeQuery();

            if (resultado.next()) {
                stopVideo();

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/menu_de_acoes.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = stage.getScene();
                scene.setRoot(root); // troca o conteúdo sem perder o estado da janela
            } else if (txtUsuario.getText().isEmpty() || txtSenha.getText().isEmpty()) {
                Alert alert = new Alert(AlertType.WARNING);
                alert.setTitle("LOGIN NÃO REALIZADO");
                alert.setHeaderText(null);
                alert.setContentText("POR FAVOR, PREENCHA TODOS OS CAMPOS OBRIGATÓRIOS!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("NÃO FOI POSSÍVEL FAZER LOGIN!");
                alert.setHeaderText(null);
                alert.setContentText("USUÁRIO OU SENHA INCORRETOS!");
                alert.showAndWait();
            }

        } catch (Exception erro) {
            erro.printStackTrace();
        }
    }

    @FXML
    private void inscrever(ActionEvent event) throws IOException {
        stopVideo();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tela_cadastro_usuario.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root); // mantém maximizado/fullscreen
        } catch (Exception erro) {
            erro.printStackTrace();
        }
    }

    private void stopVideo() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}
