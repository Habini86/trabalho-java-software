package com.project;

public class Produto {
  private int id;
  private String nome;
  private double preco;
  private int quantidade;

  public Produto(int id, String nome, double preco, int quantidade) {
    ProdutoValidator.validarId(id);
    ProdutoValidator.validarNome(nome);
    ProdutoValidator.validarPreco(preco);
    ProdutoValidator.validarQuantidade(quantidade);
    this.id = id;
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    ProdutoValidator.validarId(id);
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    ProdutoValidator.validarNome(nome);
    this.nome = nome;
  }

  public double getPreco() {
    return preco;
  }

  public void setPreco(double preco) {
    ProdutoValidator.validarPreco(preco);
    this.preco = preco;
  }

  public int getQuantidade() {
    return quantidade;
  }

  public void setQuantidade(int quantidade) {
    ProdutoValidator.validarQuantidade(quantidade);
    this.quantidade = quantidade;
  }

  // Métodos de negócio
  public boolean isDisponivel() {
    return quantidade > 0;
  }

  public void aplicarDesconto(double percentual) {
    if (percentual < 0 || percentual > 100) {
      throw new IllegalArgumentException("Percentual de desconto inválido.");
    }
    double desconto = preco * (percentual / 100.0);
    preco -= desconto;
    if (preco < 0)
      preco = 0;
  }

  public boolean venderUnidade() {
    if (quantidade <= 0) {
      return false;
    }
    quantidade--;
    return true;
  }

  public double getValorTotalEstoque() {
    return preco * quantidade;
  }

  public boolean isEsgotado() {
    return quantidade == 0;
  }

  public void reporEstoque(int qtd) {
    if (qtd <= 0) {
      throw new IllegalArgumentException("Quantidade para reposição deve ser positiva.");
    }
    this.quantidade += qtd;
  }
}