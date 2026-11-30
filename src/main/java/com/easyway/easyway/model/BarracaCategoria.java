package com.easyway.easyway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "barracas_categorias")
public class BarracaCategoria {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long barracasId;
  private Long categoriaId;

  public BarracaCategoria() {}

  public Long getId() {
    return id;
  }

  public Long getBarracasId() {
    return barracasId;
  }

  public Long getCategoriaId() {
    return categoriaId;
  }
}
