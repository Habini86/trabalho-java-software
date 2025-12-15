package com.project;

import java.util.Map;

public final class MaquinaRelatorio {

  // Construtor privado para evitar instanciação
  private MaquinaRelatorio() {
  }

  public static void exibirTrocoDetalhado(double troco, Map<Dinheiro, Integer> trocoMap, Dinheiro[] tiposOrdenados) {
    if (troco > 0) {
      System.out.println("Troco entregue:");
      for (Dinheiro tipo : tiposOrdenados) {
        if (trocoMap.containsKey(tipo)) {
          System.out.println(tipo.name() + ": " + trocoMap.get(tipo));
        }
      }
    }
  }

  public static void relatorioVendas(MaquinaRefrigerante maquina) {
    for (Venda v : maquina.getVendas()) {
      System.out.println("Produto: " + v.getNomeProduto() + ", Pago: " + v.getValorPago() + ", Troco: " + v.getTroco());
    }
  }

  public static void relatorioProdutos(MaquinaRefrigerante maquina) {
    System.out.println("Produtos restantes na máquina:");
    for (Produto p : maquina.getProdutos().values()) {
      System.out.println("ID: " + p.getId() + " | Produto: " + p.getNome() +
          ", Quantidade: " + p.getQuantidade() +
          ", Valor unitário: R$" + String.format("%.2f", p.getPreco()));
    }
  }

  public static void relatorioDinheiroInterno(MaquinaRefrigerante maquina) {
    System.out.println("Dinheiro na máquina:");
    double total = 0.0;
    for (Dinheiro tipo : maquina.getDinheiroInterno().keySet()) {
      int qtd = maquina.getDinheiroInterno().getOrDefault(tipo, 0);
      double valorTipo = tipo.getValor() * qtd;
      System.out
          .println(tipo.name() + " - Quantidade: " + qtd + " | Valor total: R$" + String.format("%.2f", valorTipo));
      total += valorTipo;
    }
    System.out.println("Valor total na máquina: R$" + String.format("%.2f", total));
  }
}