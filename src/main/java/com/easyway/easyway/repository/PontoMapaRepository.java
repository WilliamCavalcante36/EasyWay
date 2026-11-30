package com.easyway.easyway.repository;

import com.easyway.easyway.model.PontoMapa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PontoMapaRepository extends JpaRepository<PontoMapa, Long> {
  java.util.List<PontoMapa> findByTipo(String tipo);
}
