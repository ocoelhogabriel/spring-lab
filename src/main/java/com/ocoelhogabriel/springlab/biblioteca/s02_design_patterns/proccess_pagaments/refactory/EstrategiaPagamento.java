package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Interface comum para todos os algoritmos de processamento de pagamento.
 * <p>
 * Padrões/Conceitos: - <b>Strategy Pattern</b>: Define uma família de algoritmos de pagamento, encapsulando cada um e
 * tornando-os intercambiáveis. - <b>Open/Closed Principle (SOLID)</b>: Permite adicionar novos métodos de pagamento
 * implementando esta interface sem modificar o {@link ProcessadorPagamento}. - <b>Single Responsibility Principle
 * (SOLID)</b>: A responsabilidade de definir o contrato para processar o pagamento é isolada.
 */
public interface EstrategiaPagamento {

  /**
   * Identifica o tipo de pagamento que esta estratégia processa.
   *
   * @return O tipo de método associado a esta estratégia.
   */
  TipoPagamento getTipoMetodo();

  /**
   * Executa a lógica de processamento específica para o método de pagamento.
   *
   * @param transacao Os dados da transação a ser processada.
   */
  void processar(Transacao transacao);
}
