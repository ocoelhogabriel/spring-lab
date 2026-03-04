package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Implementação concreta da estratégia para processar pagamentos via Cartão.
 * <p>
 * Padrões/Conceitos: - <b>Strategy Pattern (Concrete Strategy)</b>: Encapsula a lógica específica de autorização e
 * captura de Cartão. - <b>Single Responsibility Principle (SOLID)</b>: Lida exclusivamente com a orquestração do
 * pagamento por Cartão.
 */
public class PagamentoCartao implements EstrategiaPagamento {

  @Override
  public TipoPagamento getTipoMetodo() {
    return TipoPagamento.CARTAO;
  }

  @Override
  public void processar(Transacao transacao) {
    System.out.println("Conectando na API do Banco Central...");
    System.out.println("Validando chave Cartão...");
    System.out.println("Gerando QRCode para o valor: " + transacao.valor());
    System.out.println("Transação Cartão " + transacao.id() + " processada com sucesso.");
  }
}
