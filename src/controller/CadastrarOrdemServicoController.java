package controller;

import dao.ClienteDAO;
import dao.OrdemServicoDAO;
import dao.VeiculoDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import model.Cliente;
import model.MostrarMensagem;
import model.OrdemServico;
import model.SalvarDadosFormulario;
import model.Veiculo;

public class CadastrarOrdemServicoController extends SalvarDadosFormulario implements MostrarMensagem {

    @FXML
    private DatePicker dpDataAbertura;

    @FXML
    private DatePicker dpDataConclusao;

    @FXML
    private TextField txtTipoServico;

    @FXML
    private TextField txtPecas;

    @FXML
    private TextField txtValorTotal;

    @FXML
    private TextField txtObservacoes;

    @FXML
    private Button btnSalvarOrdem;

    @FXML
    private Button cadastroServico;

    @FXML
    private void initialize() {
        // Preenche os campos com dados já salvos (se existirem)
        dpDataAbertura.setValue(SalvarDadosFormulario.servico.getDataAbertura());
        dpDataConclusao.setValue(SalvarDadosFormulario.servico.getDataConclusao());

        txtTipoServico.setText(SalvarDadosFormulario.servico.getTipoServico());
        txtPecas.setText(SalvarDadosFormulario.servico.getPecasUtilizadas());
        txtValorTotal.setText(String.valueOf(SalvarDadosFormulario.servico.getValorTotal()));
        txtObservacoes.setText(SalvarDadosFormulario.servico.getObservacoes());
    }

    @FXML
    private void salvarDadosFormulario() {
        // Salva os dados temporariamente no objeto servico
        SalvarDadosFormulario.servico.setDataAbertura(dpDataAbertura.getValue());
        SalvarDadosFormulario.servico.setDataConclusao(dpDataConclusao.getValue());

        SalvarDadosFormulario.servico.setTipoServico(txtTipoServico.getText());
        SalvarDadosFormulario.servico.setPecasUtilizadas(txtPecas.getText());
        SalvarDadosFormulario.servico.setValorTotal(Double.parseDouble(txtValorTotal.getText()));
        SalvarDadosFormulario.servico.setObservacoes(txtObservacoes.getText());
    }

    @Override
    public String erroNoCadastro() {
        String mensagem = "SERVIÇO NÃO FOI CADASTRADO!!";
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("ERRO NO CADASTRO");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
        return mensagem;
    }

    @Override
    public String cadastroRealizado() {
        String mensagem = "Serviço cadastrado com sucesso!";
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Cadastro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
        return mensagem;
    }

    @FXML
    private void voltarParaVeiculo(ActionEvent event) throws Exception {
        try {
            salvarDadosFormulario();
            Parent telaVeiculo = FXMLLoader.load(getClass().getResource("/view/cadastro_veiculo.fxml"));
            javafx.scene.layout.BorderPane root = (javafx.scene.layout.BorderPane) ((Node) event.getSource()).getScene()
                    .lookup("#backgroundPane");
            root.setCenter(telaVeiculo);

        } catch (Exception erro) {
            erro.printStackTrace();
        }

    }

    @FXML
    private void cadastrarServico(ActionEvent event) throws Exception {
        try {

            // Salva os dados do formulário no objeto serviço
            salvarDadosFormulario();

            // Recupera os dados preenchidos nas telas anteriores
            Cliente cliente = SalvarDadosFormulario.cliente;
            Veiculo veiculo = SalvarDadosFormulario.veiculo;
            OrdemServico servico = SalvarDadosFormulario.servico;

            // Chama Os DAOs para salvar
            ClienteDAO cDao = new ClienteDAO();
            int clienteId = cDao.salvarCliente(cliente);

            VeiculoDAO vDao = new VeiculoDAO();
            int veiculoId = vDao.salvarVeiculo(veiculo, clienteId);

            OrdemServicoDAO osDao = new OrdemServicoDAO();
            osDao.salvarOrdemServico(servico, clienteId, veiculoId);

            // Mostra que o cadastro deu certo
            cadastroRealizado();

            // Faz a Limpeza dos dados para não ficar nos campos quando voltar para
            // cadastrar outro serviço
            SalvarDadosFormulario.limparTudo();

            Parent telaCliente = FXMLLoader.load(getClass().getResource("/view/cadastro_cliente.fxml"));
            javafx.scene.layout.BorderPane root = (javafx.scene.layout.BorderPane) ((Node) event.getSource()).getScene()
                    .lookup("#backgroundPane");
            root.setCenter(telaCliente);

        } catch (Exception erro) {
            erro.printStackTrace(); // imprime erros no console
            erroNoCadastro();
        }
    }

}
