package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Enumeração dos tipos de pagamento suportados pelo sistema.
 * <p>
 * Facilita a identificação do método no padrão Strategy.
 */
public enum TipoPagamento {
  PIX, CARTAO, BOLETO;

  /**
   * Converte uma string no tipo de pagamento correspondente.
   *
   * @param metodo A string representando o método de pagamento.
   * @return O {@link TipoPagamento} correspondente.
   * @throws IllegalArgumentException se o método não for reconhecido.
   */
  public static TipoPagamento fromString(String metodo) {
    for (TipoPagamento tipo : TipoPagamento.values()) {
      if (tipo.name().equalsIgnoreCase(metodo.trim())) {
        return tipo;
      }
    }
    throw new IllegalArgumentException("Método de pagamento desconhecido: " + metodo);
  }
}
