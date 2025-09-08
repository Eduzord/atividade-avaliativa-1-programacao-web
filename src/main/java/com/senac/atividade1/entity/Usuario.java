package com.senac.atividade1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="usuario_id")
    private int id;

    @Column(name="usuario_nome")
    private String nome;

    @Column(name="usuario_matricula")
    private String matricula;

    @Column(name="usuario_tipo")
    private int tipo;

    @Column(name="usuario_status")
    private int status;

    @Column(name="usuario_log_data_criacao")
    private LocalDateTime dataCriacao;

//    @ManyToOne
//    @JoinColumn(name = "usuario_lod_responsavel_id")
//    @JsonIgnore
//    private Usuario usuario;
//
//    @OneToMany(mappedBy = "usuario")
//    private List<Usuario> usuarioResponsavel;

    @OneToMany(mappedBy = "usuario")
    private List<ReservaAlocacao> reservas;

    @OneToMany(mappedBy = "usuario")
    private List<PlanejamentoAlocacao> planejamentoAlocacaos;

    @OneToMany(mappedBy = "usuario")
    private List<RegistroUtilizacaoAmbiente> registroUtilizacaoAmbientes;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

//    public Usuario getUsuario() {
//        return usuario;
//    }
//
//    public void setUsuario(Usuario usuario) {
//        this.usuario = usuario;
//    }
//
//    public List<Usuario> getUsuarioResponsavel() {
//        return usuarioResponsavel;
//    }
//
//    public void setUsuarioResponsavel(List<Usuario> usuarioResponsavel) {
//        this.usuarioResponsavel = usuarioResponsavel;
//    }

    public List<ReservaAlocacao> getReservas() {
        return reservas;
    }

    public void setReservas(List<ReservaAlocacao> reservas) {
        this.reservas = reservas;
    }

    public List<PlanejamentoAlocacao> getPlanejamentoAlocacaos() {
        return planejamentoAlocacaos;
    }

    public void setPlanejamentoAlocacaos(List<PlanejamentoAlocacao> planejamentoAlocacaos) {
        this.planejamentoAlocacaos = planejamentoAlocacaos;
    }

    public List<RegistroUtilizacaoAmbiente> getRegistroUtilizacaoAmbientes() {
        return registroUtilizacaoAmbientes;
    }

    public void setRegistroUtilizacaoAmbientes(List<RegistroUtilizacaoAmbiente> registroUtilizacaoAmbientes) {
        this.registroUtilizacaoAmbientes = registroUtilizacaoAmbientes;
    }
}
