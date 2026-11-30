package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class Produto {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private String descricao;
  private java.math.BigDecimal preco;

  public Produto() {}

  public Long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public String getDescricao() {
    return descricao;
  }

  public java.math.BigDecimal getPreco() {
    return preco;
  }
}
