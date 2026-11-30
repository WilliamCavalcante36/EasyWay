package com.easyway.easyway;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("demo")
@Transactional
class ApiTest {
  @Autowired MockMvc api;
  @Autowired JdbcTemplate db;

  @Test
  void lista() throws Exception {
    api.perform(get("/api/barracas"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(5));
  }

  @Test
  void buscaProduto() throws Exception {
    api.perform(get("/api/barracas").param("busca", "FONE"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Tech Demo"));
  }

  @Test
  void buscaNomeComEspacos() throws Exception {
    api.perform(get("/api/barracas").param("busca", "  tech  "))
        .andExpect(jsonPath("$.length()").value(1));
  }

  @Test
  void semResultados() throws Exception {
    api.perform(get("/api/barracas").param("busca", "inexistente"))
        .andExpect(jsonPath("$.length()").value(0));
  }

  @Test
  void detalhe() throws Exception {
    api.perform(get("/api/barracas/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.produtos.length()").value(2))
        .andExpect(jsonPath("$.categorias[0].nome").value("Eletronicos"));
  }

  @Test
  void inexistente() throws Exception {
    api.perform(get("/api/barracas/999")).andExpect(status().isNotFound());
  }

  @Test
  void menorCaminho() throws Exception {
    api.perform(get("/api/rotas?origemId=1&barracaId=1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.distanciaMetros").value(100.0))
        .andExpect(jsonPath("$.tempoEstimadoSegundos").value(100))
        .andExpect(jsonPath("$.pontos[*].id").value(contains(1, 2, 4)));
  }

  @Test
  void origemIgualDestino() throws Exception {
    api.perform(get("/api/rotas?origemId=4&barracaId=1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.distanciaMetros").value(0.0))
        .andExpect(jsonPath("$.pontos.length()").value(1));
  }

  @Test
  void caminhoInverso() throws Exception {
    api.perform(get("/api/rotas?origemId=4&barracaId=2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.distanciaMetros").value(150.0));
  }

  @Test
  void semCaminho() throws Exception {
    db.update("delete from conexoes where origem_id=9 or destino_id=9");
    api.perform(get("/api/rotas?origemId=1&barracaId=5"))
        .andExpect(status().isUnprocessableEntity());
  }

  @Test
  void respeitaSentidoUnico() throws Exception {
    db.update("delete from conexoes where origem_id=4 or destino_id=4");
    db.update(
        "insert into conexoes(origem_id,destino_id,distancia_metros,bidirecional) values"
            + " (2,4,50,false)");
    api.perform(get("/api/rotas?origemId=4&barracaId=2"))
        .andExpect(status().isUnprocessableEntity());
  }

  @Test
  void origemInexistente() throws Exception {
    api.perform(get("/api/rotas?origemId=999&barracaId=1")).andExpect(status().isNotFound());
  }

  @Test
  void semAcesso() throws Exception {
    db.update("update barracas set ponto_mapa_id=null where id=1");
    api.perform(get("/api/rotas?origemId=1&barracaId=1"))
        .andExpect(status().isUnprocessableEntity());
  }

  @Test
  void parametrosInvalidos() throws Exception {
    api.perform(get("/api/rotas?origemId=-1&barracaId=1")).andExpect(status().isBadRequest());
    api.perform(get("/api/rotas?origemId=abc&barracaId=1")).andExpect(status().isBadRequest());
    api.perform(get("/api/rotas?origemId=1")).andExpect(status().isBadRequest());
  }

  @Test
  void mapa() throws Exception {
    api.perform(get("/api/mapa"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.pontos.length()").value(9))
        .andExpect(jsonPath("$.aviso").value(containsString("DEMONSTRACAO")));
  }

  @Test
  void entradaProxima() throws Exception {
    api.perform(get("/api/entradas/proxima?latitude=-15.8&longitude=-47.9"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.ponto.id").value(1))
        .andExpect(jsonPath("$.distanciaLinhaRetaMetros").value(0.0));
  }

  @Test
  void coordenadasInvalidas() throws Exception {
    api.perform(get("/api/entradas/proxima?latitude=100&longitude=0"))
        .andExpect(status().isBadRequest());
  }

  @Test
  void listaEntradas() throws Exception {
    api.perform(get("/api/entradas"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(2));
  }
}
