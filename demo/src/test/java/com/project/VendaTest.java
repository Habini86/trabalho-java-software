package com.project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VendaTest {

  @Test
  void testCriacaoVenda() {
    System.out.println("[V01] Deve ser possível criar uma venda corretamente.");
    Produto produto = new Produto(1, "Coca-Cola", 5.0, 10);
    Venda venda = new Venda(produto, 6.0, 1.0);
    assertEquals(produto, venda.getProduto());
    assertEquals(6.0, venda.getValorPago());
    assertEquals(1.0, venda.getTroco());
  }

  @Test
  void testValoresNegativosConstrutor() {
    System.out.println("[V02] Não deve ser possível criar venda com valores negativos.");
    Produto produto = new Produto(2, "Pepsi", 3.0, 2);
    assertThrows(IllegalArgumentException.class, () -> new Venda(produto, -2.0, 1.0));
    assertThrows(IllegalArgumentException.class, () -> new Venda(produto, 2.0, -1.0));
    assertThrows(IllegalArgumentException.class, () -> new Venda(produto, -2.0, -1.0));
  }

  @Test
  void testValoresNegativosSetters() {
    System.out.println("[V03] Não deve ser possível definir valores negativos nos setters.");
    Produto produto = new Produto(3, "Guaraná", 2.5, 3);
    Venda venda = new Venda(produto, 2.0, 1.0);
    assertThrows(IllegalArgumentException.class, () -> venda.setValorPago(-5.0));
    assertThrows(IllegalArgumentException.class, () -> venda.setTroco(-2.0));
  }

  @Test
  void testIsVendaValida() {
    System.out.println("[V04] Deve validar venda apenas se produto existe, tem estoque e valor pago suficiente.");
    Produto produto = new Produto(4, "Fanta", 3.0, 2);
    Venda venda = new Venda(produto, 3.0, 0.0);
    assertTrue(venda.isVendaValida());
    venda.setValorPago(2.0);
    assertFalse(venda.isVendaValida());
    Produto produtoSemEstoque = new Produto(5, "Sprite", 4.0, 0);
    venda.setProduto(produtoSemEstoque);
    venda.setValorPago(4.0);
    assertFalse(venda.isVendaValida());
    venda.setProduto(null);
    assertFalse(venda.isVendaValida());
  }

  @Test
  void testPercentualDesconto() {
    System.out.println("[V05] Deve calcular corretamente o percentual de desconto.");
    Produto produto = new Produto(6, "Pepsi", 5.0, 2);
    Venda venda = new Venda(produto, 4.0, 1.0);
    assertEquals(20.0, venda.getPercentualDesconto(), 0.01);
    venda.setValorPago(5.0);
    assertEquals(0.0, venda.getPercentualDesconto(), 0.01);
    venda.setValorPago(6.0);
    assertEquals(0.0, venda.getPercentualDesconto(), 0.01);
  }

  @Test
  void testValorEconomizado() {
    System.out.println("[V06] Deve calcular corretamente o valor economizado.");
    Produto produto = new Produto(7, "Guaraná", 4.0, 3);
    Venda venda = new Venda(produto, 3.0, 1.0);
    assertEquals(1.0, venda.getValorEconomizado(), 0.01);
    venda.setValorPago(4.0);
    assertEquals(0.0, venda.getValorEconomizado(), 0.01);
    venda.setValorPago(5.0);
    assertEquals(0.0, venda.getValorEconomizado(), 0.01);
  }

  @Test
  void testHouveTroco() {
    System.out.println("[V07] Deve indicar corretamente se houve troco.");
    Produto produto = new Produto(8, "Coca-Cola", 5.0, 2);
    Venda venda = new Venda(produto, 6.0, 1.0);
    assertTrue(venda.houveTroco());
    venda.setTroco(0.0);
    assertFalse(venda.houveTroco());
  }

  @Test
  void testResumoVenda() {
    System.out.println("[V08] Deve gerar resumo da venda corretamente.");
    Produto produto = new Produto(9, "Pepsi", 5.0, 2);
    Venda venda = new Venda(produto, 4.0, 1.0);
    String resumo = venda.resumoVenda();
    assertTrue(resumo.contains("Produto: Pepsi"));
    assertTrue(resumo.contains("Valor Pago: R$4.00"));
    assertTrue(resumo.contains("Troco: R$1.00"));
    assertTrue(resumo.contains("Desconto: 20.00%"));
    venda.setValorPago(5.0);
    resumo = venda.resumoVenda();
    assertFalse(resumo.contains("Desconto:"));
  }
}