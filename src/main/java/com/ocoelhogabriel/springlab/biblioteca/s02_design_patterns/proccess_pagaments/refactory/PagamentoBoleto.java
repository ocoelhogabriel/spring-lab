package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Implementação concreta da estratégia para processar pagamentos via Boleto.
 * <p>
 * Padrões/Conceitos: - <b>Strategy Pattern (Concrete Strategy)</b>: Encapsula a lógica específica de geração e
 * processamento de Boletos. - <b>Single Responsibility Principle (SOLID)</b>: Lida exclusivamente com a orquestração do
 * pagamento por Boleto.
 */
public class PagamentoBoleto implements EstrategiaPagamento {

  @Override
  public TipoPagamento getTipoMetodo() {
    return TipoPagamento.BOLETO;
  }

  @Override
  public void processar(Transacao transacao) {
    System.out.println("Conectando na API do Banco Central...");
    System.out.println("Validando chave Boleto...");
    System.out.println("Gerando QRCode para o valor: " + transacao.valor());
    System.out.println("Transação Boleto " + transacao.id() + " processada com sucesso.");
  }
}
