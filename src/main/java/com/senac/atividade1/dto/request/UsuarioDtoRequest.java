package com.senac.atividade1.dto.request;


import jakarta.validation.constraints.NotBlank;

public class UsuarioDtoRequest {

    @NotBlank(message = "O nome é obrigatorio")
    private String nome;

    @NotBlank(message = "A matrícula é obrigatoria")
    private String matricula;

    private int tipo;

    private int idUsuarioResponsavel;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public int getIdUsuarioResponsavel() {
        return idUsuarioResponsavel;
    }

    public void setIdUsuarioResponsavel(int idUsuarioResponsavel) {
        this.idUsuarioResponsavel = idUsuarioResponsavel;
    }
}
