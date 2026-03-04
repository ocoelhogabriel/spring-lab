package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Porta de saída (Output Port) para envio de notificações.
 * <p>
 * Padrões/Conceitos: - <b>Dependency Inversion Principle (SOLID)</b>: O sistema principal não depende de serviços
 * externos, mas de um contrato de notificação. - <b>Interface Segregation Principle (SOLID)</b>: Define uma interface
 * enxuta destinada apenas para envios de notificação.
 */
public interface Notificar {

  /**
   * Envia uma mensagem de notificação a um destinatário.
   *
   * @param destinatario O destinatário da notificação.
   * @param messagem     A mensagem a ser enviada.
   */
  void enviarNotificacao(String destinatario, String messagem);
}
