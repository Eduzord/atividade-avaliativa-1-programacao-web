package com.senac.atividade1.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PlanejamentoAlocacaoDtoRequest {

    private LocalDate data;

    private LocalDateTime horaInicio;

    private LocalDateTime horaFim;

    private String observacao;

    @NotBlank(message = "O Id do Ambiente é obrigatorio")
    private int ambienteId;

    @NotBlank(message = "O Id do Usuario é obrigatorio")
    private int usuarioId;

    private int reservaAlocacaoId;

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

    public int getAmbienteId() {
        return ambienteId;
    }

    public void setAmbienteId(int ambienteId) {
        this.ambienteId = ambienteId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getReservaAlocacaoId() {
        return reservaAlocacaoId;
    }

    public void setReservaAlocacaoId(int reservaAlocacaoId) {
        this.reservaAlocacaoId = reservaAlocacaoId;
    }
}
