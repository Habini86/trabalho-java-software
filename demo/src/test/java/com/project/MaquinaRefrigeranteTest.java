package com.project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaquinaRefrigeranteTest {

  @Test
  void testAdicionarProduto() {
    System.out.println("[M01] Deve ser possível adicionar um produto.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 3.0, 15);
    maquina.adicionarProduto(produto);
    assertTrue(maquina.getProdutos().containsKey(produto.getId()));
  }

  @Test
  void testAdicionarDinheiroInterno() {
    System.out.println("[M02] Deve ser possível adicionar dinheiro interno.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_1, 5);
    assertEquals(5, maquina.getDinheiroInterno().get(Dinheiro.MOEDA_1));
  }

  @Test
  void testEfetuarCompraComTrocoDisponivel() {
    System.out.println("[M03] Deve ser possível efetuar compra com troco disponível.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 3.5, 5);
    maquina.adicionarProduto(produto);
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_1, 2);
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_050, 1);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_5, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertTrue(resultado);
    Venda venda = maquina.getVendas().get(0);
    assertEquals(1.5, venda.getTroco(), 0.001);
  }

  @Test
  void testEfetuarCompraValorExato() {
    System.out.println("[M04] Deve ser possível efetuar compra com valor exato.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Água", 2.0, 1);
    maquina.adicionarProduto(produto);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_2, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertTrue(resultado);
    Venda venda = maquina.getVendas().get(0);
    assertEquals(0.0, venda.getTroco(), 0.001);
  }

  @Test
  void testEfetuarCompraProdutoInexistente() {
    System.out.println("[M05] Não deve ser possível comprar produto inexistente.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_2, 1);

    boolean resultado = maquina.efetuarCompra(999);
    assertFalse(resultado);
  }

  @Test
  void testEfetuarCompraSemEstoque() {
    System.out.println("[M06] Não deve ser possível comprar produto sem estoque.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Pepsi", 4.0, 0);
    maquina.adicionarProduto(produto);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_5, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertFalse(resultado);
  }

  @Test
  void testCompraReduzQuantidadeProduto() {
    System.out.println("[M07] Deve reduzir a quantidade do produto após compra.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 2.0, 2);
    maquina.adicionarProduto(produto);
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_1, 2);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_2, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertTrue(resultado);
    assertEquals(1, produto.getQuantidade());
  }

  @Test
  void testNaoEfetuarCompraSemTrocoDisponivel() {
    System.out.println("[M08] Não deve ser possível efetuar compra sem troco disponível.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 3.5, 5);
    maquina.adicionarProduto(produto);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_5, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertFalse(resultado);
  }

  @Test
  void testAdicionarMultiplosProdutos() {
    System.out.println("[M09] Deve ser possível adicionar múltiplos produtos.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto1 = new Produto(0, "Sprite", 3.5, 10);
    Produto produto2 = new Produto(0, "Pepsi", 4.0, 5);
    maquina.adicionarProduto(produto1);
    maquina.adicionarProduto(produto2);
    assertEquals(2, maquina.getProdutos().size());
  }

  @Test
  void testAdicionarMultiplosTiposDinheiro() {
    System.out.println("[M10] Deve ser possível adicionar múltiplos tipos de dinheiro.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_050, 3);
    maquina.adicionarDinheiroInterno(Dinheiro.CEDULA_2, 2);
    maquina.adicionarDinheiroInterno(Dinheiro.CEDULA_5, 1);
    assertEquals(3, maquina.getDinheiroInterno().get(Dinheiro.MOEDA_050));
    assertEquals(2, maquina.getDinheiroInterno().get(Dinheiro.CEDULA_2));
    assertEquals(1, maquina.getDinheiroInterno().get(Dinheiro.CEDULA_5));
  }

  @Test
  void testInserirDinheiroCliente() {
    System.out.println("[M11] Deve ser possível inserir dinheiro do cliente.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    maquina.inserirDinheiroCliente(Dinheiro.MOEDA_1, 2);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_2, 1);
    assertEquals(2, maquina.getDinheiroCliente().get(Dinheiro.MOEDA_1));
    assertEquals(1, maquina.getDinheiroCliente().get(Dinheiro.CEDULA_2));
  }

  @Test
  void testCompraNaoAdicionaVendaSeTrocoIndisponivel() {
    System.out.println("[M12] Não deve adicionar venda se não há troco suficiente.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 2.0, 1);
    maquina.adicionarProduto(produto);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_5, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertFalse(resultado);
    assertEquals(0, maquina.getVendas().size());
  }

  @Test
  void testCompraAdicionaVenda() {
    System.out.println("[M13] Deve adicionar venda após compra.");
    MaquinaRefrigerante maquina = new MaquinaRefrigerante();
    Produto produto = new Produto(0, "Guaraná", 2.0, 2);
    maquina.adicionarProduto(produto);
    maquina.adicionarDinheiroInterno(Dinheiro.MOEDA_1, 2);
    maquina.inserirDinheiroCliente(Dinheiro.CEDULA_2, 1);

    boolean resultado = maquina.efetuarCompra(produto.getId());
    assertTrue(resultado);
    assertEquals(1, maquina.getVendas().size());
    Venda venda = maquina.getVendas().get(0);
    assertEquals(produto, venda.getProduto());
  }
}