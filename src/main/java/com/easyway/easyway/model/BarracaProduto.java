package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "barracas_produtos")
public class BarracaProduto {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long barracaId;
  private Long produtoId;

  public BarracaProduto() {}

  public Long getId() {
    return id;
  }

  public Long getBarracaId() {
    return barracaId;
  }

  public Long getProdutoId() {
    return produtoId;
  }
}
