package com.senac.atividade1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "registro_utilizacao_ambiente")
public class RegistroUtilizacaoAmbiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registro_utilizacao_ambiente_id")
    private int id;

    @Column(name = "registro_utilizacao_ambiente_hora_entrada")
    private LocalDateTime horaEntrada;

    @Column(name = "registro_utilizacao_ambiente_hora_saida")
    private LocalDateTime horaSaida;

    @Column(name = "registro_utilizacao_ambiente_status")
    private int status;

    @Column(name = "registro_utilizacao_ambiente_observacao")
    private String observacao;

    @ManyToOne
    @JoinColumn(name = "planejamento_alocacao_id")
    @JsonIgnore
    private PlanejamentoAlocacao planejamento_alocacao;

    @ManyToOne
    @JoinColumn(name = "usuario_id_retirada", nullable = false)
    @JsonIgnore
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "usuario_id_devolucao")
    @JsonIgnore
    private Usuario usuarioIdDevolucao;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    @JsonIgnore
    private Ambiente ambiente;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalDateTime getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(LocalDateTime horaSaida) {
        this.horaSaida = horaSaida;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public PlanejamentoAlocacao getPlanejamento_alocacao() {
        return planejamento_alocacao;
    }

    public void setPlanejamento_alocacao(PlanejamentoAlocacao planejamento_alocacao) {
        this.planejamento_alocacao = planejamento_alocacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getUsuarioIdDevolucao() {
        return usuarioIdDevolucao;
    }

    public void setUsuarioIdDevolucao(Usuario usuarioIdDevolucao) {
        this.usuarioIdDevolucao = usuarioIdDevolucao;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }
}
