package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

import java.math.*;

/**
 * Representa uma transação financeira no sistema.
 * <p>
 * Padroes/Conceitos: - <b>Immutable Data Carrier (Record)</b>: Garante que os
 * dados da transação não sejam modificados
 * após a criação. - <b>Fail-Fast Validation</b>: Valida suas próprias regras de
 * negócio (valor > 0) no construtor.
 *
 * @param id     Identificador único da transação.
 * @param metodo Tipo do método de pagamento utilizado.
 * @param valor  Valor monetário da transação.
 * @param status Estado atual da transação.
 */
public record Transacao(
    String id,
    String metodo,
    BigDecimal valor,
    StatusPagamento status) {

  public Transacao {
    if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Valor inválido para transação.");
    }
  }

  /**
   * Cria uma nova instância da transação com o status modificado, mantendo
   * os outros dados inalterados para preservar a imutabilidade do record.
   *
   * @param novoStatus O novo status da transação.
   * @return Uma nova instância de {@link Transacao}.
   */
  public Transacao withStatus(StatusPagamento novoStatus) {
    return new Transacao(this.id, this.metodo, this.valor, novoStatus);
  }
}
