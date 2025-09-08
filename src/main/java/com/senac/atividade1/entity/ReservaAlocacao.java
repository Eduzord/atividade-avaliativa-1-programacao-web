package com.senac.atividade1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reserva_alocacao")
public class ReservaAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reserva_alocacao_id")
    private int id;

    @Column(name = "reserva_alocacao_justificativa")
    private String justificativa;

    @Column(name = "reserva_alaocacao_data")
    private LocalDate data;

    @Column(name = "reserva_alocacao_hora_inicio")
    private LocalDateTime horaInicio;

    @Column(name = "reserva_alocacao_hora_fim")
    private LocalDateTime horaFim;

    @Column(name = "reserva_alocacao_status")
    private int status;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonIgnore
    private Usuario usuario;

    @OneToMany(mappedBy = "reserva_alocacao")
    private List<PlanejamentoAlocacao> planejamentoAlocacaos;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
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

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<PlanejamentoAlocacao> getPlanejamentoAlocacaos() {
        return planejamentoAlocacaos;
    }

    public void setPlanejamentoAlocacaos(List<PlanejamentoAlocacao> planejamentoAlocacaos) {
        this.planejamentoAlocacaos = planejamentoAlocacaos;
    }
}
