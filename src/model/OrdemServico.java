package model;

import java.time.LocalDate;

public class OrdemServico {
    // Atributos
    private int idOrdemDeServico;
    private LocalDate dataAbertura;
    private LocalDate dataConclusao;
    private String tipoServico;
    private String pecasUtilizadas;
    private double valorTotal;
    private String observacoes;

    // Construtor vazio
    public OrdemServico() {
    }

    // Construtor com todos os campos, incluindo o ID
    public OrdemServico(
            int idOrdemDeServico,
            LocalDate dataAbertura,
            LocalDate dataConclusao,
            String tipoServico,
            String pecasUtilizadas,
            double valorTotal,
            String observacoes) {
        this.idOrdemDeServico = idOrdemDeServico;
        this.dataAbertura = dataAbertura;
        this.dataConclusao = dataConclusao;
        this.tipoServico = tipoServico;
        this.pecasUtilizadas = pecasUtilizadas;
        this.valorTotal = valorTotal;
        this.observacoes = observacoes;
    }

    // Getters e Setters
    public int getIdOrdemDeServico() {
        return idOrdemDeServico;
    }

    public void setIdOrdemDeServico(int idOrdemDeServico) {
        this.idOrdemDeServico = idOrdemDeServico;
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

    public String getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
    }

    public String getPecasUtilizadas() {
        return pecasUtilizadas;
    }

    public void setPecasUtilizadas(String pecasUtilizadas) {
        this.pecasUtilizadas = pecasUtilizadas;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
