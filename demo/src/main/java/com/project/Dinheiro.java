package com.project;

public enum Dinheiro {
  MOEDA_050(0.5),
  MOEDA_1(1.0),
  CEDULA_2(2.0),
  CEDULA_5(5.0),
  CEDULA_10(10.0);

  private final double valor;

  Dinheiro(double valor) {
    this.valor = valor;
  }

  public double getValor() {
    return valor;
  }
}
