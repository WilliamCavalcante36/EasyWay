package com.easyway.easyway.repository;

import com.easyway.easyway.model.Barraca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BarracaRepository extends JpaRepository<Barraca, Long> {

  @Query(
      "select distinct b from Barraca b where :busca = '' or lower(b.nome) like lower(concat('%',"
          + " :busca, '%')) or b.id in (select bp.barracaId from BarracaProduto bp, Produto p where"
          + " bp.produtoId = p.id and lower(p.nome) like lower(concat('%', :busca, '%')))")
  java.util.List<Barraca> buscar(@Param("busca") String busca);
}
