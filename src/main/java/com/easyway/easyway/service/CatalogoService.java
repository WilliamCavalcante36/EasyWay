package com.easyway.easyway.service;

import com.easyway.easyway.dto.Respostas.*;
import com.easyway.easyway.model.*;
import com.easyway.easyway.repository.*;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class CatalogoService {
  private final BarracaRepository barracas;
  private final ProdutoRepository produtos;
  private final BarracaProdutoRepository ofertas;
  private final CategoriaRepository categorias;
  private final BarracaCategoriaRepository classificacoes;

  public CatalogoService(
      BarracaRepository b,
      ProdutoRepository p,
      BarracaProdutoRepository o,
      CategoriaRepository c,
      BarracaCategoriaRepository cl) {
    barracas = b;
    produtos = p;
    ofertas = o;
    categorias = c;
    classificacoes = cl;
  }

  public static BarracaResumo resumo(Barraca b) {
    return new BarracaResumo(
        b.getId(),
        b.getNome(),
        b.getDescricao(),
        b.getLatitude(),
        b.getLongitude(),
        b.getPontoMapaId());
  }

  public List<BarracaResumo> listar(String busca) {
    return barracas.buscar(busca == null ? "" : busca.trim()).stream()
        .map(CatalogoService::resumo)
        .toList();
  }

  public Detalhe detalhe(Long id) {
    Barraca b =
        barracas
            .findById(id)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Barraca inexistente"));
    Set<Long> ids =
        ofertas.findAll().stream()
            .filter(o -> o.getBarracaId().equals(id))
            .map(BarracaProduto::getProdutoId)
            .collect(Collectors.toSet());
    Set<Long> cats =
        classificacoes.findAll().stream()
            .filter(c -> c.getBarracasId().equals(id))
            .map(BarracaCategoria::getCategoriaId)
            .collect(Collectors.toSet());
    return new Detalhe(
        resumo(b),
        produtos.findAllById(ids).stream()
            .map(p -> new ProdutoResumo(p.getId(), p.getNome(), p.getDescricao(), p.getPreco()))
            .toList(),
        categorias.findAllById(cats).stream()
            .map(c -> new CategoriaResumo(c.getId(), c.getNome(), c.getDescricao()))
            .toList());
  }
}
