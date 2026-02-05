package model;

public class SalvarDadosFormulario {

    // salva os dados do cliente para quando voltar a tela ele aparece os dados 
    // antes ele apagava quando voltava

    public static Cliente cliente = new Cliente();
    public static Veiculo veiculo = new Veiculo();
    public static OrdemServico servico = new OrdemServico();

    // outro problema depois de cadastrado ele voltava tudo preenchido 
    // criado esse método para limpar depois de cadastrado
    public static void limparTudo() {
        cliente = new Cliente();
        veiculo = new Veiculo();
        servico = new OrdemServico();
    }

}
