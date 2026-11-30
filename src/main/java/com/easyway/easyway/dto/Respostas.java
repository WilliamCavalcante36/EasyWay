package com.easyway.easyway.dto;

import java.math.BigDecimal;
import java.util.List;

public final class Respostas {
  private Respostas() {}

  public record BarracaResumo(
      Long id,
      String nome,
      String descricao,
      BigDecimal latitude,
      BigDecimal longitude,
      Long pontoMapaId) {}

  public record ProdutoResumo(Long id, String nome, String descricao, BigDecimal preco) {}

  public record CategoriaResumo(Long id, String nome, String descricao) {}

  public record Detalhe(
      BarracaResumo barraca, List<ProdutoResumo> produtos, List<CategoriaResumo> categorias) {}

  public record Ponto(
      Long id, String nome, String tipo, double x, double y, Double latitude, Double longitude) {}

  public record Trecho(
      Long origemId, Long destinoId, double distanciaMetros, boolean bidirecional) {}

  public record Mapa(String aviso, List<Ponto> pontos, List<Trecho> conexoes) {}

  public record Rota(
      Long origemId,
      Long barracaId,
      double distanciaMetros,
      long tempoEstimadoSegundos,
      List<Ponto> pontos,
      String aviso) {}

  public record Entrada(Ponto ponto, double distanciaLinhaRetaMetros, String aviso) {}
}
