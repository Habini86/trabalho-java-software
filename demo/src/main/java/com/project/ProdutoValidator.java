package com.project;

public final class ProdutoValidator {
  private ProdutoValidator() {
  }

  public static void validarId(int id) {
    if (id < 0) {
      throw new IllegalArgumentException("ID não pode ser negativo.");
    }
  }

  public static void validarNome(String nome) {
    if (nome == null || nome.isEmpty()) {
      throw new IllegalArgumentException("Nome não pode ser nulo ou vazio.");
    }
  }

  public static void validarPreco(double preco) {
    if (preco < 0) {
      throw new IllegalArgumentException("Preço não pode ser negativo.");
    }
  }

  public static void validarQuantidade(int quantidade) {
    if (quantidade < 0) {
      throw new IllegalArgumentException("Quantidade não pode ser negativa.");
    }
  }
}