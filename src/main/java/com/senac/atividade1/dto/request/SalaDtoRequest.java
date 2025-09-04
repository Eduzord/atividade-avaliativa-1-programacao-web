package com.senac.atividade1.dto.request;

import jakarta.validation.constraints.NotBlank;

public class SalaDtoRequest {

    private String bloco;

    private int capacidade;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    public String getBloco() {
        return bloco;
    }

    public void setBloco(String bloco) {
        this.bloco = bloco;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
