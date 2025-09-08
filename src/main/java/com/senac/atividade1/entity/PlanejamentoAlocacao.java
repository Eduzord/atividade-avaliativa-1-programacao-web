package com.senac.atividade1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "planejamento_alocacao")
public class PlanejamentoAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "planejamento_alocacao_id")
    private int id;

    @Column(name = "planejamento_alocacao_data")
    private LocalDate data;

    @Column(name = "planejamento_alocacao_hora_inicio")
    private LocalDateTime horaInicio;

    @Column(name = "planejamento_alocacao_hora_fim")
    private LocalDateTime horaFim;

    @Column(name = "planejamento_alocacao_observacao")
    private String observacao;

    @Column(name = "planejamento_alocacao_status")
    private int status;

    @OneToMany(mappedBy = "planejamento_alocacao")
    private List<RegistroUtilizacaoAmbiente> registroUtilizacaoAmbientes;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    @JsonIgnore
    private Ambiente ambiente;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonIgnore
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "reserva_alocacao_id")
    @JsonIgnore
    private ReservaAlocacao reserva_alocacao;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalDateTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalDateTime horaFim) {
        this.horaFim = horaFim;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ReservaAlocacao getReserva_alocacao() {
        return reserva_alocacao;
    }

    public void setReserva_alocacao(ReservaAlocacao reserva_alocacao) {
        this.reserva_alocacao = reserva_alocacao;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistroUtilizacaoAmbientes() {
        return registroUtilizacaoAmbientes;
    }

    public void setRegistroUtilizacaoAmbientes(List<RegistroUtilizacaoAmbiente> registroUtilizacaoAmbientes) {
        this.registroUtilizacaoAmbientes = registroUtilizacaoAmbientes;
    }
}
