package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

/**
 * Implementação concreta de notificador via E-mail (SMTP simulado).
 * <p>
 * Padrões/Conceitos: - <b>Adapter Pattern (Driven Adapter)</b>: Adapta uma tecnologia específica (E-mail/SMTP) para
 * suprir a porta {@link Notificar}. - <b>Infrastructure Code</b>: Isola os detalhes de hardware/rede (E-mail) das
 * entidades de domínio.
 */
public class EmailNotificador implements Notificar {

  @Override
  public void enviarNotificacao(String destinatario, String messagem) {
    System.out.println("[SMTP] Conectando ao servidor...");
    System.out.println("[SMTP] Enviando para " + destinatario + ": " + messagem);
  }
}
