package model;

public abstract class Pessoa {
    // Atributos
    private int id_cliente;
    private String nome;
    private String telefone;
    private String telefone2;
    private String endereco;

    // Métodos Construtores
    public Pessoa() {

    }

    public Pessoa(int id_cliente, String nome, String telefone, String telefone2, String endereco) {
        this.id_cliente = id_cliente;
        this.nome = nome;
        this.telefone = telefone;
        this.telefone2 = telefone2;
        this.endereco = endereco;
    }

    // Métodos Getters e Setters
    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTelefone2() {
        return telefone2;
    }

    public void setTelefone2(String telefone2) {
        this.telefone2 = telefone2;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

}
