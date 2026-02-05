package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import model.SalvarDadosFormulario;

public class CadastrarVeiculoController {

    @FXML
    private TextField txtPlaca;

    @FXML
    private ComboBox<String> cbFabricante;

    @FXML
    private ComboBox<String> cbModelo;

    @FXML
    private ComboBox<Integer> cbAno;

    @FXML
    private TextField txtCor;

    @FXML
    private ComboBox<String> cbCombustivel;

    @FXML
    private TextField txtQuilometragem;

    @FXML
    private Button voltarParaCliente;

    @FXML
    private Button avancarParaServico;

    @FXML
    private void anoVeiculo() {
        cbAno.getItems().addAll(
                1950, 1951, 1952, 1953, 1954, 1955, 1956, 1957, 1958, 1959, 1960, 1961, 1962, 1963, 1964, 1965, 1966,
                1967, 1968, 1969,
                1970, 1971, 1972, 1973, 1974, 1975, 1976, 1977, 1978, 1979, 1980, 1981, 1982, 1983, 1984, 1985, 1986,
                1987, 1988, 1989,
                1990, 1991, 1992, 1993, 1994, 1995, 1996, 1997, 1998, 1999, 2000, 2001, 2002, 2003, 2004, 2005, 2006,
                2007, 2008, 2009,
                2010, 2011, 2012, 2013, 2014, 2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022, 2023, 2024, 2025, 2026,
                2027, 2028, 2029,
                2030, 2031, 2032, 2033, 2034, 2035, 2036, 2037, 2038, 2039, 2040, 2041, 2042, 2043, 2044, 2045, 2046,
                2047, 2048, 2049,
                2050, 2051, 2052, 2053, 2054, 2055, 2056, 2057, 2058, 2059, 2060, 2061, 2062, 2063, 2064, 2065, 2066,
                2067, 2068, 2069,
                2070, 2071, 2072, 2073, 2074, 2075, 2076, 2077, 2078, 2079, 2080, 2081, 2082, 2083, 2084, 2085, 2086,
                2087, 2088, 2089,
                2090, 2091, 2092, 2093, 2094, 2095, 2096, 2097, 2098, 2099, 2100);
    }

    @FXML
    private void pegarFabricantesBD() {
        ObservableList<String> fabricante = FXCollections.observableArrayList();
        String sqlFabricante = "SELECT nome FROM fabricantes";

        try (Connection conFab = DriverManager.getConnection("jdbc:mysql://localhost:3306/oficinadb", "root",
                "Codigo10");
                PreparedStatement stmt = conFab.prepareStatement(sqlFabricante);
                ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {
                fabricante.add(resultado.getString("nome"));
            }

        } catch (Exception erro) {
            erro.printStackTrace();
        }

        cbFabricante.setItems(fabricante);

        // Adiciona o listener antes de setar algum valor
        cbFabricante.setOnAction(event -> {
            String fabricanteSelecionado = cbFabricante.getValue();
            if (fabricanteSelecionado != null) {
                pegarModelosDoFab(fabricanteSelecionado);
            }
        });

        // Se quiser já selecionar o primeiro fabricante automaticamente
        if (!fabricante.isEmpty()) {
            cbFabricante.setValue(fabricante.get(0)); // seta o valor
            pegarModelosDoFab(fabricante.get(0)); // força o carregamento dos modelos
        }
    }

    @FXML
    private void pegarModelosDoFab(String fabricanteSelecionado) {
        ObservableList<String> modelos = FXCollections.observableArrayList();

        String sqlFabricanteId = "SELECT id FROM fabricantes WHERE nome = ?";
        String sqlModelos = "SELECT nome FROM modelos WHERE fabricante_id = ?";

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/oficinadb", "root", "Codigo10");
                PreparedStatement stmtFab = con.prepareStatement(sqlFabricanteId)) {

            stmtFab.setString(1, fabricanteSelecionado);
            ResultSet resultadoFab = stmtFab.executeQuery();

            if (resultadoFab.next()) {
                int fabricanteId = resultadoFab.getInt("id");

                try (PreparedStatement stmtModel = con.prepareStatement(sqlModelos)) {
                    stmtModel.setInt(1, fabricanteId);
                    ResultSet resultadoModel = stmtModel.executeQuery();

                    while (resultadoModel.next()) {
                        modelos.add(resultadoModel.getString("nome"));
                    }
                }
            }

            cbModelo.setItems(modelos);

        } catch (Exception erro) {
            erro.printStackTrace();
        }
    }

    @FXML
    public void initialize() {

        pegarFabricantesBD();

        anoVeiculo();

        cbCombustivel.getItems().addAll("Gasolina", "Etanol ", "Diesel", "GNV", "Eletrico", "Metanol", "Nitro-metano");

        txtPlaca.setText(SalvarDadosFormulario.veiculo.getPlaca());
        txtCor.setText(SalvarDadosFormulario.veiculo.getCor());
        txtQuilometragem.setText(SalvarDadosFormulario.veiculo.getQuilometragem());
        cbModelo.setValue(SalvarDadosFormulario.veiculo.getModelo());
        cbFabricante.setValue(SalvarDadosFormulario.veiculo.getFabricante());
        cbAno.setValue(SalvarDadosFormulario.veiculo.getAnoModelo());
        cbCombustivel.setValue(SalvarDadosFormulario.veiculo.getTipoCombustivel());

    }

    @FXML
    private void SalvarDadosFormulario() {
        SalvarDadosFormulario.veiculo.setPlaca(txtPlaca.getText());
        SalvarDadosFormulario.veiculo.setCor(txtCor.getText());
        SalvarDadosFormulario.veiculo.setQuilometragem(txtQuilometragem.getText());
        SalvarDadosFormulario.veiculo.setModelo(cbModelo.getValue());
        SalvarDadosFormulario.veiculo.setFabricante(cbFabricante.getValue());
        SalvarDadosFormulario.veiculo.setAnoModelo(cbAno.getValue());
        SalvarDadosFormulario.veiculo.setTipoCombustivel(cbCombustivel.getValue());
    }

    @FXML
    private void voltarParaCliente(ActionEvent event) throws IOException {
        SalvarDadosFormulario();

        AnchorPane telaCliente = FXMLLoader.load(getClass().getResource("/view/cadastro_cliente.fxml"));

        BorderPane root = (BorderPane) ((Node) event.getSource()).getScene().lookup("#backgroundPane");
        root.setCenter(telaCliente);
    }

    @FXML
    private void avancarParaServico(ActionEvent event) throws IOException {
        SalvarDadosFormulario();

        AnchorPane telaServico = FXMLLoader.load(getClass().getResource("/view/cadastro_servico.fxml"));

        BorderPane root = (BorderPane) ((Node) event.getSource()).getScene().lookup("#backgroundPane");
        root.setCenter(telaServico);
    }
}
