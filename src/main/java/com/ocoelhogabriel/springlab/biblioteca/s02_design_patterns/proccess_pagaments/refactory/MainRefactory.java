package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

import java.math.*;
import java.util.*;

/**
 * Ponto de entrada do sistema que demonstra o acoplamento das peças do refatoramento.
 * <p>
 * Padrões/Conceitos: - <b>Composition Root Pattern</b>: Responsável por instanciar e "costurar" as dependências da
 * aplicação em um único lugar, garantindo as injeções de dependência antes de acionar a regra de negócio.
 */
public class MainRefactory {

  public static void main(String[] args) {
    // 1. Instanciar infraestrutura (Adapters)
    var repository = new H2TransacaoRepository();
    var notificador = new EmailNotificador();

    // 2. Instanciar estratégias
    Set<EstrategiaPagamento> estrategias = Set.of(new PagamentoPix(), new PagamentoCartao(), new PagamentoBoleto());

    // 3. Injetar dependências no Use Case
    var processador = new ProcessadorPagamento(repository, notificador, estrategias);

    // 4. Executar regra de negócio
    System.out.println("--- Testando PIX ---");
    processador.processar(TipoPagamento.PIX, new BigDecimal("150.00"), "gabriel@email.com");

    System.out.println("--- Testando CARTAO ---");
    processador.processar(TipoPagamento.CARTAO, new BigDecimal("200.00"), "gabriel@email.com");

    System.out.println("--- Testando BOLETO ---");
    processador.processar(TipoPagamento.BOLETO, new BigDecimal("1000.00"), "gabriel@email.com");

  }
}
