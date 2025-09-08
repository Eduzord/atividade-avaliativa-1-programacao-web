package com.senac.atividade1.repository;

import com.senac.atividade1.entity.Ambiente;
import com.senac.atividade1.entity.DiasSemAlocacao;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiasSemAlocacaoRepository extends JpaRepository<DiasSemAlocacao, Integer> {

    @Query("SELECT d FROM DiasSemAlocacao d WHERE d.status >0")
    List<DiasSemAlocacao> listarDiasSemAlocacaoAtivos();

    @Query("SELECT d FROM DiasSemAlocacao d WHERE d.id = :id AND d.status > 0")
    DiasSemAlocacao obterDiaSemAlocacaoAtivoPorId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("UPDATE DiasSemAlocacao d SET d.status = -1 WHERE d.id = :id")
    int apagadorLogico(@Param("id") int id);

}
