package com.senac.atividade1.dto.response;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class ReservaDtoResponse {

    private int id;

    private LocalDateTime fim;

    private LocalDateTime inicio;

    private String reservadoPara;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public void setFim(LocalDateTime fim) {
        this.fim = fim;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public String getReservadoPara() {
        return reservadoPara;
    }

    public void setReservadoPara(String reservadoPara) {
        this.reservadoPara = reservadoPara;
    }
}
