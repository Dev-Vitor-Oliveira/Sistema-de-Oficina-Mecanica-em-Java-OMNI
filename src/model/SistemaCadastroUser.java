package model;

public class SistemaCadastroUser {
    // Atributos
    private int idUsuario;

    private String usuario;
    private String senha;

    // Me´todos Construtores
    public SistemaCadastroUser() {
    }

    public SistemaCadastroUser(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;
    }

    // Métodos Getters e Setters
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}
