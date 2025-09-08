package com.senac.atividade1.repository;

import com.senac.atividade1.entity.ReservaAlocacao;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaAlocacaoRepository extends JpaRepository<ReservaAlocacao, Integer> {

    @Query("SELECT r FROM ReservaAlocacao r WHERE r.status >0")
    List<ReservaAlocacao> listarReservasAlocacaoAtivas();

    @Query("SELECT r FROM ReservaAlocacao r WHERE r.id = :id AND r.status >0")
    ReservaAlocacao obterReservaAlocacaoAtivaPorId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("UPDATE ReservaAlocacao r SET r.status = -1 WHERE r.id = :id")
    int apagadorLogico(@Param("id") int id);

}
