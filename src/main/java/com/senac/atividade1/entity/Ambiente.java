package com.senac.atividade1.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "ambiente")
public class Ambiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ambiente_id")
    private int ambienteId;

    @Column(name = "ambiente_descricao",length = 45)
    private String descricao;


    @Column(name = "ambiente_andar", nullable = false)
    private int andar;

    @Column(name = "ambiente_tipo", length = 45)
    private String tipo;

    @Column(name = "ambiente_numero_pcs")
    private int numeroPcs;

    @Column(name = "ambiente_capacidade")
    private int capacidade;

    @Column(name = "ambiente_status")
    private int status;

    @OneToMany(mappedBy = "ambiente")
    private List<DiasSemAlocacao> dias;

    @OneToMany(mappedBy = "ambiente")
    private List<PlanejamentoAlocacao> planejamentoAlocacaos;

    @OneToMany(mappedBy = "ambiente")
    private List<RegistroUtilizacaoAmbiente> registroUtilizacaoAmbientes;

    public int getAmbienteId() {
        return ambienteId;
    }

    public void setAmbienteId(int ambienteId) {
        this.ambienteId = ambienteId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNumeroPcs() {
        return numeroPcs;
    }

    public void setNumeroPcs(int numeroPcs) {
        this.numeroPcs = numeroPcs;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public List<DiasSemAlocacao> getDias() {
        return dias;
    }

    public void setDias(List<DiasSemAlocacao> dias) {
        this.dias = dias;
    }
}
