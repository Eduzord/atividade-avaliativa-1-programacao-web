package com.senac.atividade1.dto.response;

import com.senac.atividade1.entity.Ambiente;
import com.senac.atividade1.entity.Usuario;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PlanejamentoAlocacaoDtoResponse {

    private LocalDate data;

    private LocalDateTime horaInicio;

    private LocalDateTime horaFim;

    private Ambiente ambiente;

    private Usuario usuario;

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
}
