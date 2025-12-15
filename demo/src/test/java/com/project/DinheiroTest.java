package com.project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DinheiroTest {

  @Test
  void testValoresEnum() {
    System.out.println("[D01] Deve ser possível obter o valor de cada tipo de dinheiro.");
    assertEquals(0.5, Dinheiro.MOEDA_050.getValor());
    assertEquals(1.0, Dinheiro.MOEDA_1.getValor());
    assertEquals(2.0, Dinheiro.CEDULA_2.getValor());
    assertEquals(5.0, Dinheiro.CEDULA_5.getValor());
    assertEquals(10.0, Dinheiro.CEDULA_10.getValor());
  }

  @Test
  void testNomeEnum() {
    System.out.println("[D02] Deve ser possível obter o nome de cada tipo de dinheiro.");
    assertEquals("MOEDA_050", Dinheiro.MOEDA_050.name());
    assertEquals("MOEDA_1", Dinheiro.MOEDA_1.name());
    assertEquals("CEDULA_2", Dinheiro.CEDULA_2.name());
    assertEquals("CEDULA_5", Dinheiro.CEDULA_5.name());
    assertEquals("CEDULA_10", Dinheiro.CEDULA_10.name());
  }

  @Test
  void testTodosOsValoresPositivos() {
    System.out.println("[D03] Todos os valores de dinheiro devem ser positivos.");
    for (Dinheiro d : Dinheiro.values()) {
      assertTrue(d.getValor() > 0, "Valor deve ser positivo");
    }
  }

  @Test
  void testQuantidadeEnums() {
    System.out.println("[D04] Deve existir exatamente 5 tipos de dinheiro.");
    assertEquals(5, Dinheiro.values().length);
  }

  @Test
  void testValueOfEnum() {
    System.out.println("[D05] Deve ser possível obter o enum pelo nome.");
    assertEquals(Dinheiro.MOEDA_050, Dinheiro.valueOf("MOEDA_050"));
    assertEquals(Dinheiro.MOEDA_1, Dinheiro.valueOf("MOEDA_1"));
    assertEquals(Dinheiro.CEDULA_2, Dinheiro.valueOf("CEDULA_2"));
    assertEquals(Dinheiro.CEDULA_5, Dinheiro.valueOf("CEDULA_5"));
    assertEquals(Dinheiro.CEDULA_10, Dinheiro.valueOf("CEDULA_10"));
  }
}