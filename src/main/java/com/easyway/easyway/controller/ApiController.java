package com.easyway.easyway.controller;

import com.easyway.easyway.dto.Respostas.*;
import com.easyway.easyway.service.*;
import jakarta.validation.constraints.*;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Validated
public class ApiController {
  private final CatalogoService catalogo;
  private final RotaService rotas;

  public ApiController(CatalogoService c, RotaService r) {
    catalogo = c;
    rotas = r;
  }

  @GetMapping("/barracas")
  public List<BarracaResumo> listar(
      @RequestParam(defaultValue = "") @Size(max = 120) String busca) {
    return catalogo.listar(busca);
  }

  @GetMapping("/barracas/{id}")
  public Detalhe detalhe(@PathVariable @Positive Long id) {
    return catalogo.detalhe(id);
  }

  @GetMapping("/mapa")
  public Mapa mapa() {
    return rotas.mapa();
  }

  @GetMapping("/entradas")
  public List<Ponto> entradas() {
    return rotas.entradas();
  }

  @GetMapping("/rotas")
  public Rota rota(@RequestParam @Positive Long origemId, @RequestParam @Positive Long barracaId) {
    return rotas.calcular(origemId, barracaId);
  }

  @GetMapping("/entradas/proxima")
  public Entrada proxima(
      @RequestParam @DecimalMin("-90") @DecimalMax("90") double latitude,
      @RequestParam @DecimalMin("-180") @DecimalMax("180") double longitude) {
    return rotas.proxima(latitude, longitude);
  }
}
