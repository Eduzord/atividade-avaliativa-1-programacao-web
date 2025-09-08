package com.senac.atividade1.dto.request;

import java.time.LocalDateTime;

public class RegistroUtilizacaoAmbienteDtoRequest {

    private LocalDateTime horaEntrada;

    private LocalDateTime horaSaida;

    private String observacao;

    private int planejamentoAlocacaoId;

    private int usuarioIdRetirada;

    private int usuarioIdDevolucao;

    private int ambienteId;

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalDateTime getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(LocalDateTime horaSaida) {
        this.horaSaida = horaSaida;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getPlanejamentoAlocacaoId() {
        return planejamentoAlocacaoId;
    }

    public void setPlanejamentoAlocacaoId(int planejamentoAlocacaoId) {
        this.planejamentoAlocacaoId = planejamentoAlocacaoId;
    }

    public int getUsuarioIdRetirada() {
        return usuarioIdRetirada;
    }

    public void setUsuarioIdRetirada(int usuarioIdRetirada) {
        this.usuarioIdRetirada = usuarioIdRetirada;
    }

    public int getUsuarioIdDevolucao() {
        return usuarioIdDevolucao;
    }

    public void setUsuarioIdDevolucao(int usuarioIdDevolucao) {
        this.usuarioIdDevolucao = usuarioIdDevolucao;
    }

    public int getAmbienteId() {
        return ambienteId;
    }

    public void setAmbienteId(int ambienteId) {
        this.ambienteId = ambienteId;
    }
}
