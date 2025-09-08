package com.senac.atividade1.repository;

import com.senac.atividade1.entity.PlanejamentoAlocacao;
import com.senac.atividade1.entity.RegistroUtilizacaoAmbiente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistroUtilizacaoAmbienteRepository extends JpaRepository<RegistroUtilizacaoAmbiente, Integer> {

    @Query("SELECT r FROM RegistroUtilizacaoAmbiente r WHERE r.status >0")
    List<RegistroUtilizacaoAmbiente> listarRegistroUtilizacaoAmbienteAtivos();

    @Query("SELECT r FROM RegistroUtilizacaoAmbiente r WHERE r.id = :id AND r.status > 0")
    RegistroUtilizacaoAmbiente obterRegistroUtilizacaoAmbienteAtivoPorId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("UPDATE RegistroUtilizacaoAmbiente r SET r.status = -1 WHERE r.id = :id")
    int apagadorLogico(@Param("id") int id);



}
