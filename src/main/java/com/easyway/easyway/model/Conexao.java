package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "conexoes")
public class Conexao {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long origemId;
  private Long destinoId;
  private double distanciaMetros;
  private boolean bidirecional;

  public Conexao() {}

  public Long getId() {
    return id;
  }

  public Long getOrigemId() {
    return origemId;
  }

  public Long getDestinoId() {
    return destinoId;
  }

  public double getDistanciaMetros() {
    return distanciaMetros;
  }

  public boolean getBidirecional() {
    return bidirecional;
  }
}
