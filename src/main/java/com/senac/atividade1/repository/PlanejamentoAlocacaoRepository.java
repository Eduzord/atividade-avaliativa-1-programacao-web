package com.senac.atividade1.repository;

import com.senac.atividade1.entity.DiasSemAlocacao;
import com.senac.atividade1.entity.PlanejamentoAlocacao;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanejamentoAlocacaoRepository extends JpaRepository<PlanejamentoAlocacao, Integer> {

    @Query("SELECT p FROM PlanejamentoAlocacao p WHERE p.status >0")
    List<PlanejamentoAlocacao> listarPlanejamentoAlocacaoAtivos();

    @Query("SELECT p FROM PlanejamentoAlocacao p WHERE p.id = :id AND p.status > 0")
    PlanejamentoAlocacao obterPlanejamentoAlocacaoAtivoPorId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("UPDATE PlanejamentoAlocacao p SET p.status = -1 WHERE p.id = :id")
    int apagadorLogico(@Param("id") int id);



}
