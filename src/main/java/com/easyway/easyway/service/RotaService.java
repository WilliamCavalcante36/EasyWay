package com.easyway.easyway.service;

import com.easyway.easyway.dto.Respostas.*;
import com.easyway.easyway.model.*;
import com.easyway.easyway.repository.*;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class RotaService {
  private final PontoMapaRepository pontos;
  private final ConexaoRepository conexoes;
  private final BarracaRepository barracas;
  private final double velocidade;
  private final String aviso;

  public RotaService(
      PontoMapaRepository p,
      ConexaoRepository c,
      BarracaRepository b,
      @Value("${easyway.velocidade-metros-segundo:1.0}") double v,
      @Value("${easyway.aviso-mapa}") String a) {
    if (!Double.isFinite(v) || v <= 0)
      throw new IllegalArgumentException("Velocidade deve ser positiva");
    pontos = p;
    conexoes = c;
    barracas = b;
    velocidade = v;
    aviso = a;
  }

  public static Ponto dto(PontoMapa p) {
    return new Ponto(
        p.getId(), p.getNome(), p.getTipo(), p.getX(), p.getY(), p.getLatitude(), p.getLongitude());
  }

  public Mapa mapa() {
    return new Mapa(
        aviso,
        pontos.findAll().stream().map(RotaService::dto).toList(),
        conexoes.findAll().stream()
            .map(
                c ->
                    new Trecho(
                        c.getOrigemId(),
                        c.getDestinoId(),
                        c.getDistanciaMetros(),
                        c.getBidirecional()))
            .toList());
  }

  public List<Ponto> entradas() {
    return pontos.findByTipo("ENTRADA").stream().map(RotaService::dto).toList();
  }

  private record Aresta(Long destino, double distancia) {}

  private record Visita(Long id, double distancia) {}

  public Rota calcular(Long origem, Long barracaId) {
    Map<Long, PontoMapa> mapa =
        pontos.findAll().stream().collect(Collectors.toMap(PontoMapa::getId, p -> p));
    if (!mapa.containsKey(origem))
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Origem inexistente");
    Barraca b =
        barracas
            .findById(barracaId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Barraca inexistente"));
    Long destino = b.getPontoMapaId();
    if (destino == null || !mapa.containsKey(destino))
      throw new ResponseStatusException(
          HttpStatus.UNPROCESSABLE_ENTITY, "Barraca sem acesso cadastrado no mapa");
    Map<Long, List<Aresta>> grafo = new HashMap<>();
    mapa.keySet().forEach(id -> grafo.put(id, new ArrayList<>()));
    for (Conexao c : conexoes.findAll()) {
      if (!grafo.containsKey(c.getOrigemId())
          || !grafo.containsKey(c.getDestinoId())
          || !Double.isFinite(c.getDistanciaMetros())
          || c.getDistanciaMetros() <= 0)
        throw new ResponseStatusException(
            HttpStatus.INTERNAL_SERVER_ERROR, "Conexao invalida no mapa");
      grafo.get(c.getOrigemId()).add(new Aresta(c.getDestinoId(), c.getDistanciaMetros()));
      if (c.getBidirecional())
        grafo.get(c.getDestinoId()).add(new Aresta(c.getOrigemId(), c.getDistanciaMetros()));
    }
    Map<Long, Double> distancias = new HashMap<>();
    Map<Long, Long> anteriores = new HashMap<>();
    PriorityQueue<Visita> fila = new PriorityQueue<>(Comparator.comparingDouble(Visita::distancia));
    distancias.put(origem, 0.0);
    fila.add(new Visita(origem, 0));
    while (!fila.isEmpty()) {
      Visita atual = fila.poll();
      if (atual.distancia() > distancias.getOrDefault(atual.id(), Double.POSITIVE_INFINITY))
        continue;
      if (atual.id().equals(destino)) break;
      for (Aresta aresta : grafo.get(atual.id())) {
        double nova = atual.distancia() + aresta.distancia();
        if (nova < distancias.getOrDefault(aresta.destino(), Double.POSITIVE_INFINITY)) {
          distancias.put(aresta.destino(), nova);
          anteriores.put(aresta.destino(), atual.id());
          fila.add(new Visita(aresta.destino(), nova));
        }
      }
    }
    if (!distancias.containsKey(destino))
      throw new ResponseStatusException(
          HttpStatus.UNPROCESSABLE_ENTITY, "Nao existe caminho entre esses pontos");
    LinkedList<Ponto> caminho = new LinkedList<>();
    for (Long id = destino; id != null; id = anteriores.get(id))
      caminho.addFirst(dto(mapa.get(id)));
    double distancia = distancias.get(destino);
    return new Rota(
        origem, barracaId, distancia, (long) Math.ceil(distancia / velocidade), caminho, aviso);
  }

  public Entrada proxima(double latitude, double longitude) {
    PontoMapa entrada =
        pontos.findByTipo("ENTRADA").stream()
            .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
            .min(
                Comparator.comparingDouble(
                    p -> distancia(latitude, longitude, p.getLatitude(), p.getLongitude())))
            .orElseThrow(
                () ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Sem entradas georreferenciadas"));
    return new Entrada(
        dto(entrada),
        distancia(latitude, longitude, entrada.getLatitude(), entrada.getLongitude()),
        aviso
            + " Sugestao por distancia em linha reta. Confirme a entrada. A precisao depende do"
            + " celular.");
  }

  private static double distancia(double lat1, double lon1, double lat2, double lon2) {
    double dlat = Math.toRadians(lat2 - lat1), dlon = Math.toRadians(lon2 - lon1);
    double a =
        Math.pow(Math.sin(dlat / 2), 2)
            + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.pow(Math.sin(dlon / 2), 2);
    return 6371000 * 2 * Math.asin(Math.sqrt(Math.min(1, a)));
  }
}
