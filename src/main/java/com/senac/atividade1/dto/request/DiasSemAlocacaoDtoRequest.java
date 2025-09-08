package com.senac.atividade1.dto.request;

import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalTime;

public class DiasSemAlocacaoDtoRequest {

    private LocalDate data;

    private int diaSemana;

    private LocalTime horarioInicio;

    private Local horarioFim;

    public LocalDate getData() {
        return data;
    }

    private int ambienteId;

    public int getAmbienteId() {
        return ambienteId;
    }

    public void setAmbienteId(int ambienteId) {
        this.ambienteId = ambienteId;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(int diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public Local getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(Local horarioFim) {
        this.horarioFim = horarioFim;
    }
}
