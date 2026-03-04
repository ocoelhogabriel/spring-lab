package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Porta de saída (Output Port) para acesso a dados de transação.
 * <p>
 * Padrões/Conceitos: - <b>Repository Pattern</b>: Abstrai os detalhes de persistência de dados. - <b>Dependency
 * Inversion Principle (SOLID)</b>: O Use Case depende desta abstração e não de uma implementação de banco de dados
 * específica.
 */
public interface TransacaoRepository {

  /**
   * Persiste uma transação na base de dados.
   *
   * @param transacao A transação a ser salva.
   */
  void salvar(Transacao transacao);
}
