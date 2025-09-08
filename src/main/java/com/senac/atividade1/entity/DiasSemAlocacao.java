package com.senac.atividade1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name = "dias_sem_alocacao")
public class DiasSemAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dias_sem_alocacao_id")
    private int id;

    @Column(name = "dias_sem_alocacao_data")
    private LocalDate data;

    @Column(name = "dias_sem_alocacao_dia_semana")
    private int diaSemana;

    @Column(name = "dias_sem_alocacao_horario_inicio")
    private LocalTime horarioInicio;

    @Column(name = "dias_sem_alocacao_horario_fim")
    private LocalTime horarioFim;

    @Column(name = "dias_sem_alocacao_status")
    private int status;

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

    public LocalDate getData() {
        return data;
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

    public LocalTime getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(LocalTime horarioFim) {
        this.horarioFim = horarioFim;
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
}
