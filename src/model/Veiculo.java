package model;

public class Veiculo {
    // Atributos
    private int id_veiculo;
    private String placa;
    private String fabricante;
    private String modelo;
    private int anoModelo;
    private String cor;
    private String tipoCombustivel;
    private String quilometragem;

    
    // Metodos Construtores
    
    public Veiculo() {
    }
    
    public Veiculo(
        int id_veiculo,
        String placa,
        String fabricante,
        String modelo,
        int anoModelo,
        String cor,
        String tipoCombustivel,
        String quilometragem) {
        this.id_veiculo = id_veiculo;
        this.placa = placa;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.anoModelo = anoModelo;
        this.cor = cor;
        this.tipoCombustivel = tipoCombustivel;
        this.quilometragem = quilometragem;
    }

    
    // Métodos Getters e Setters
    public int getId_veiculo() {
        return id_veiculo;
    }

    public void setId_veiculo(int id_veiculo) {
        this.id_veiculo = id_veiculo;
    }
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getFabricante() {
        return fabricante;
    }
    
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public void setAnoModelo(int anoModelo) {
        this.anoModelo = anoModelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public String getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(String quilometragem) {
        this.quilometragem = quilometragem;
    }

}
