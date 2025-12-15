package com.project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

  @Test
  void testCriacaoProdutoValido() {
    System.out.println("[P01] Deve ser possível criar um produto válido.");
    Produto produto = new Produto(1, "Coca-Cola", 5.0, 10);
    assertEquals(1, produto.getId());
    assertEquals("Coca-Cola", produto.getNome());
    assertEquals(5.0, produto.getPreco());
    assertEquals(10, produto.getQuantidade());
    assertTrue(produto.isDisponivel());
    assertFalse(produto.isEsgotado());
  }

  @Test
  void testAtualizacaoCamposProduto() {
    System.out.println("[P02] Deve ser possível atualizar todos os campos do produto.");
    Produto produto = new Produto(2, "Fanta", 4.0, 5);
    produto.setId(3);
    produto.setNome("Sprite");
    produto.setPreco(4.5);
    produto.setQuantidade(8);
    assertEquals(3, produto.getId());
    assertEquals("Sprite", produto.getNome());
    assertEquals(4.5, produto.getPreco());
    assertEquals(8, produto.getQuantidade());
  }

  @Test
  void testAplicarDescontoValido() {
    System.out.println("[P03] Deve ser possível aplicar desconto válido.");
    Produto produto = new Produto(4, "Guaraná", 10.0, 5);
    produto.aplicarDesconto(10.0);
    assertEquals(9.0, produto.getPreco(), 0.01);
    produto.aplicarDesconto(100.0);
    assertEquals(0.0, produto.getPreco(), 0.01);
  }

  @Test
  void testAplicarDescontoInvalido() {
    System.out.println("[P04] Não deve ser possível aplicar desconto inválido.");
    Produto produto = new Produto(5, "Pepsi", 5.0, 5);
    assertThrows(IllegalArgumentException.class, () -> produto.aplicarDesconto(-5.0));
    assertThrows(IllegalArgumentException.class, () -> produto.aplicarDesconto(150.0));
  }

  @Test
  void testVenderUnidadeDisponivel() {
    System.out.println("[P05] Deve ser possível vender unidade quando há estoque.");
    Produto produto = new Produto(6, "Fanta", 3.0, 2);
    assertTrue(produto.venderUnidade());
    assertEquals(1, produto.getQuantidade());
    assertTrue(produto.venderUnidade());
    assertEquals(0, produto.getQuantidade());
    assertFalse(produto.venderUnidade());
  }

  @Test
  void testValorTotalEstoque() {
    System.out.println("[P06] Deve calcular corretamente o valor total do estoque.");
    Produto produto = new Produto(7, "Sprite", 2.0, 5);
    assertEquals(10.0, produto.getValorTotalEstoque(), 0.01);
    produto.setQuantidade(0);
    assertEquals(0.0, produto.getValorTotalEstoque(), 0.01);
  }

  @Test
  void testReporEstoqueValido() {
    System.out.println("[P07] Deve ser possível repor estoque com valor positivo.");
    Produto produto = new Produto(8, "Água", 1.0, 1);
    produto.reporEstoque(5);
    assertEquals(6, produto.getQuantidade());
  }

  @Test
  void testCriacaoProdutoComValoresNegativos() {
    System.out.println("[P08] Não deve ser possível criar produto com valores negativos.");
    assertThrows(IllegalArgumentException.class, () -> new Produto(1, "Água", -2.0, 5));
    assertThrows(IllegalArgumentException.class, () -> new Produto(1, "Água", 2.0, -5));
    assertThrows(IllegalArgumentException.class, () -> new Produto(-1, "Água", 2.0, 5));
    assertThrows(IllegalArgumentException.class, () -> new Produto(1, "Água", -2.0, -5));
  }

  @Test
  void testCriacaoProdutoComNomeNuloOuVazio() {
    System.out.println("[P09] Não deve ser possível criar produto com nome nulo ou vazio.");
    assertThrows(IllegalArgumentException.class, () -> new Produto(1, null, 2.0, 1));
    assertThrows(IllegalArgumentException.class, () -> new Produto(1, "", 2.0, 1));
  }
}