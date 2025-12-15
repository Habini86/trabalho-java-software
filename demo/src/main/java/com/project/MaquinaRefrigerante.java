package com.project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

public class MaquinaRefrigerante {
  private final Map<Integer, Produto> produtos = new HashMap<>();
  private final Map<Dinheiro, Integer> dinheiroInterno = new HashMap<>();
  private final List<Venda> vendas = new ArrayList<>();
  private final Map<Dinheiro, Integer> dinheiroCliente = new HashMap<>();
  private final Dinheiro[] tiposOrdenados;

  public MaquinaRefrigerante() {
    tiposOrdenados = Dinheiro.values();
    Arrays.sort(tiposOrdenados, (a, b) -> Double.compare(b.getValor(), a.getValor())); // Maior para menor
  }

  public Map<Integer, Produto> getProdutos() {
    return produtos;
  }

  public Map<Dinheiro, Integer> getDinheiroInterno() {
    return dinheiroInterno;
  }

  public List<Venda> getVendas() {
    return vendas;
  }

  public Map<Dinheiro, Integer> getDinheiroCliente() {
    return dinheiroCliente;
  }

  private int proximoId = 1;

  public void adicionarProduto(Produto produto) {
    if (produto.getId() == 0) {
      produto.setId(proximoId++);
    } else if (produto.getId() >= proximoId) {
      proximoId = produto.getId() + 1;
    }
    produtos.put(produto.getId(), produto);
  }

  public void adicionarDinheiroInterno(Dinheiro tipo, int quantidade) {
    dinheiroInterno.put(tipo, dinheiroInterno.getOrDefault(tipo, 0) + quantidade);
  }

  public void inserirDinheiroCliente(Dinheiro tipo, int quantidade) {
    dinheiroCliente.put(tipo, dinheiroCliente.getOrDefault(tipo, 0) + quantidade);
  }

  public boolean efetuarCompra(int idProduto) {
    Produto produto = produtos.get(idProduto);
    if (!validarCompra(produto))
      return false;

    double totalInserido = calcularTotalInserido();
    double troco = totalInserido - produto.getPreco();

    adicionarDinheiroClienteAoInterno();

    Map<Dinheiro, Integer> trocoMap = calcularTroco(troco);
    double trocoRestante = calcularTrocoRestante(troco, trocoMap);

    if (trocoRestante > 0.001) {
      reverterDinheiroCliente();
      dinheiroCliente.clear();
      return false;
    }

    produto.setQuantidade(produto.getQuantidade() - 1);
    vendas.add(new Venda(produto, totalInserido, troco));
    dinheiroCliente.clear();

    MaquinaRelatorio.exibirTrocoDetalhado(troco, trocoMap, tiposOrdenados);

    return true;
  }

  private boolean validarCompra(Produto produto) {
    if (produto == null || produto.getQuantidade() <= 0)
      return false;
    double totalInserido = calcularTotalInserido();
    return totalInserido >= produto.getPreco();
  }

  private double calcularTotalInserido() {
    return dinheiroCliente.entrySet().stream().mapToDouble(e -> e.getKey().getValor() * e.getValue()).sum();
  }

  private void adicionarDinheiroClienteAoInterno() {
    for (Map.Entry<Dinheiro, Integer> entry : dinheiroCliente.entrySet()) {
      dinheiroInterno.put(entry.getKey(), dinheiroInterno.getOrDefault(entry.getKey(), 0) + entry.getValue());
    }
  }

  private Map<Dinheiro, Integer> calcularTroco(double troco) {
    Map<Dinheiro, Integer> trocoMap = new HashMap<>();
    double trocoRestante = troco;
    for (Dinheiro tipo : tiposOrdenados) {
      int qtdDisponivel = dinheiroInterno.getOrDefault(tipo, 0);
      int qtdTroco = 0;
      while (trocoRestante >= tipo.getValor() && qtdDisponivel > 0) {
        trocoRestante = Math.round((trocoRestante - tipo.getValor()) * 100.0) / 100.0;
        qtdDisponivel--;
        qtdTroco++;
      }
      if (qtdTroco > 0) {
        trocoMap.put(tipo, qtdTroco);
        dinheiroInterno.put(tipo, dinheiroInterno.get(tipo) - qtdTroco);
      }
    }
    return trocoMap;
  }

  private double calcularTrocoRestante(double troco, Map<Dinheiro, Integer> trocoMap) {
    double trocoRestante = troco;
    for (Map.Entry<Dinheiro, Integer> entry : trocoMap.entrySet()) {
      trocoRestante -= entry.getKey().getValor() * entry.getValue();
    }
    trocoRestante = Math.round(trocoRestante * 100.0) / 100.0;
    return trocoRestante;
  }

  private void reverterDinheiroCliente() {
    for (Map.Entry<Dinheiro, Integer> entry : dinheiroCliente.entrySet()) {
      dinheiroInterno.put(entry.getKey(), dinheiroInterno.get(entry.getKey()) - entry.getValue());
    }
  }
}