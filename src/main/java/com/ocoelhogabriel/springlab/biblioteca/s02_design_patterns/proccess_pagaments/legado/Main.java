package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.legado;

import java.math.*;

public class Main {

  public static void main(String[] args) {
    ProcessadorPagamento processador = new ProcessadorPagamento();

    System.out.println("--- Testando PIX ---");
    processador.processar("PIX", new BigDecimal("150.00"), "gabriel@email.com");

    System.out.println("\n--- Testando Cartão ---");
    processador.processar("CARTAO", new BigDecimal("299.90"), "gabriel@email.com");

    System.out.println("\n--- Testando Boleto ---");
    processador.processar("BOLETO", new BigDecimal("500.00"), "gabriel@email.com");
  }
}
