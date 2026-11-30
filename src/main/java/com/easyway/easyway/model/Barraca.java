package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "barracas")
public class Barraca {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private String descricao;
  private java.math.BigDecimal latitude;
  private java.math.BigDecimal longitude;
  private Long pontoMapaId;

  public Barraca() {}

  public Long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public String getDescricao() {
    return descricao;
  }

  public java.math.BigDecimal getLatitude() {
    return latitude;
  }

  public java.math.BigDecimal getLongitude() {
    return longitude;
  }

  public Long getPontoMapaId() {
    return pontoMapaId;
  }
}
