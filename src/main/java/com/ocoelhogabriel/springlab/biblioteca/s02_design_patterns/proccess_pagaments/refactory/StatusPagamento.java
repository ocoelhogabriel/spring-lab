package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Enumeração que define os possíveis estados de uma transação ao longo de seu ciclo de vida.
 */
public enum StatusPagamento {
  PROCESSANDO, CONCLUIDO, PENDENTE, FALHOU;

  /**
   * Converte uma string no status de pagamento correspondente.
   *
   * @param metodo A string representando o status.
   * @return O {@link StatusPagamento} correspondente.
   * @throws IllegalArgumentException se o status não for reconhecido.
   */
  public static StatusPagamento fromString(String metodo) {
    for (StatusPagamento tipo : StatusPagamento.values()) {
      if (tipo.name().equalsIgnoreCase(metodo.trim())) {
        return tipo;
      }
    }
    throw new IllegalArgumentException("Status de pagamento desconhecido: " + metodo);
  }
}
