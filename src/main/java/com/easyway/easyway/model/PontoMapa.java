package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pontos_mapa")
public class PontoMapa {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private String tipo;
  private double x;
  private double y;
  private Double latitude;
  private Double longitude;

  public PontoMapa() {}

  public Long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public String getTipo() {
    return tipo;
  }

  public double getX() {
    return x;
  }

  public double getY() {
    return y;
  }

  public Double getLatitude() {
    return latitude;
  }

  public Double getLongitude() {
    return longitude;
  }
}
