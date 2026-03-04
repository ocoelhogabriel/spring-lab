package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Implementação concreta da estratégia para processar pagamentos via PIX.
 * <p>
 * Padrões/Conceitos: - <b>Strategy Pattern (Concrete Strategy)</b>: Encapsula a lógica específica do fluxo de pagamento
 * instantâneo (PIX). - <b>Single Responsibility Principle (SOLID)</b>: Lida exclusivamente com a orquestração do
 * pagamento por PIX.
 */
public class PagamentoPix implements EstrategiaPagamento {

  @Override
  public TipoPagamento getTipoMetodo() {
    return TipoPagamento.PIX;
  }

  @Override
  public void processar(Transacao transacao) {
    System.out.println("Conectando na API do Banco Central...");
    System.out.println("Validando chave PIX...");
    System.out.println("Gerando QRCode para o valor: " + transacao.valor());
    System.out.println("Transação PIX " + transacao.id() + " processada com sucesso.");
  }
}
