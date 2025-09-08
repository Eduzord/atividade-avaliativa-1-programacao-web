package com.senac.atividade1.dto.response;

import java.time.LocalDate;

public class DiasSemAlocacaoDtoResponse {

    private int id;

    private LocalDate data;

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
}
