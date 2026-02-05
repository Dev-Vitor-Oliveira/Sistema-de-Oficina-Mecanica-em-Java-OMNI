package model;

public class Cliente extends Pessoa {
    // Atributos
    private String documento;

    // Métodos Construtores
    public Cliente() {

    }

    public Cliente(int id_cliente, String nome, String telefone, String telefone2, String endereco, String documento) {
        super(id_cliente, nome, telefone, telefone2, endereco);
        this.documento = documento;
    }

    // Métodos Getters e Setters
    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
