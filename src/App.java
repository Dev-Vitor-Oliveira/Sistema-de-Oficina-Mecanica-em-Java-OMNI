import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) throws Exception {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            // URL urlTelaInicio = getClass().getResource("/view/menu_de_acoes.fxml");
            URL urlTelaInicio = getClass().getResource("/view/telaInicio.fxml");
            // URL urlTelaInicio = getClass().getResource("/view/table_view_cliente.fxml");

            Parent rootInicio = FXMLLoader.load(urlTelaInicio);

            // Abre a janela Inicial Tela De Inicio onde o usuário ele loga e vai para a
            // Tela De Inicio --> tela de cadastro do cliente --> veiculo --> serviço -->
            // cliente.
            primaryStage.setTitle("Organização Manutenção Navegação Inteligente");
            primaryStage.setScene(new Scene(rootInicio));
            primaryStage.show();
        } catch (Exception erro) {
            erro.printStackTrace();
            String mensagem = "PROGRAMA NÃO PODE SER INICIADO";
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("ERRO");
            alert.setHeaderText(null);
            alert.setContentText(mensagem);
            alert.showAndWait();
            return;
        }

    }

}