package com.senac.atividade1.repository;

import com.senac.atividade1.entity.Ambiente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmbienteRepository extends JpaRepository<Ambiente, Integer> {

    @Query("SELECT a FROM Ambiente a WHERE a.status >0")
    List<Ambiente> listarAmbientesAtivos();

    @Query("SELECT a FROM Ambiente a WHERE a.id = :id AND a.status > 0")
    Ambiente obterAmbienteAtivoPorId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("UPDATE Ambiente a SET a.status = -1 WHERE a.id = :id")
    int apagadorLogico(@Param("id") int id);

}
