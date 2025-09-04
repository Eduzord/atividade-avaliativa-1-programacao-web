package com.senac.atividade1.repository;

import com.senac.atividade1.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SalaRepository extends JpaRepository<Sala, Integer> {


}
