package model;

import java.time.LocalDate;

public class ServicoCompleto {
    
    // Atributos OrdemServico
    private int idOrdemDeServico;
    
    // Atributos cliente
    private String nome;

    // Atributos Veiculo
    private String placa;
    private String modelo;
    private String tipoCombustivel;
    private String quilometragem;

    // Atributos OrdemServico
    private String tipoServico;
    private LocalDate dataAbertura;
    private LocalDate dataConclusao;
    private String pecasUtilizadas;
    private String observacoes;
    private double valorTotal;

    public ServicoCompleto(){}

    public ServicoCompleto(int idOrdemDeServico, String nome, String placa, String modelo, String tipoCombustivel,
            String quilometragem, String tipoServico, LocalDate dataAbertura, LocalDate dataConclusao,
            String pecasUtilizadas, String observacoes, double valorTotal) {
        this.idOrdemDeServico = idOrdemDeServico;
        this.nome = nome;
        this.placa = placa;
        this.modelo = modelo;
        this.tipoCombustivel = tipoCombustivel;
        this.quilometragem = quilometragem;
        this.tipoServico = tipoServico;
        this.dataAbertura = dataAbertura;
        this.dataConclusao = dataConclusao;
        this.pecasUtilizadas = pecasUtilizadas;
        this.observacoes = observacoes;
        this.valorTotal = valorTotal;
    }


    // Métodos Getters e Setters
    public int getIdOrdemDeServico() {
        return idOrdemDeServico;
    }
    public void setIdOrdemDeServico(int idOrdemDeServico) {
        this.idOrdemDeServico = idOrdemDeServico;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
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
    public String getTipoServico() {
        return tipoServico;
    }
    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
    }
    public LocalDate getDataAbertura() {
        return dataAbertura;
    }
    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
    public LocalDate getDataConclusao() {
        return dataConclusao;
    }
    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
    public String getPecasUtilizadas() {
        return pecasUtilizadas;
    }
    public void setPecasUtilizadas(String pecasUtilizadas) {
        this.pecasUtilizadas = pecasUtilizadas;
    }
    public String getObservacoes() {
        return observacoes;
    }
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    public double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    

}