package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.legado;


public class ServicoEmail {

  public void conectarServidorSmtp() {
    System.out.println("Conectando ao servidor SMTP...");
  }

  public void enviar(String destinatario, String mensagem) {
    System.out.println("Enviando e-mail para: " + destinatario);
    System.out.println("Conteúdo da mensagem: " + mensagem);
    System.out.println("E-mail enviado com sucesso.");
  }
}