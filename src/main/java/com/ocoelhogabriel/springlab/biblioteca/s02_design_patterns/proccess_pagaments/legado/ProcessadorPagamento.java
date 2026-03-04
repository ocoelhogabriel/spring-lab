package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.legado;

import java.math.*;
import java.util.*;

public class ProcessadorPagamento {

  public void processar(String metodo, BigDecimal valor, String emailUsuario) {
    if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Valor inválido para transação.");
    }

    String idTransacao = UUID.randomUUID().toString();

    if ("PIX".equalsIgnoreCase(metodo)) {
      System.out.println("Conectando na API do Banco Central...");
      System.out.println("Validando chave PIX...");
      System.out.println("Gerando QRCode para o valor: " + valor);
      System.out.println("Transação PIX " + idTransacao + " processada com sucesso.");
    } else if ("CARTAO".equalsIgnoreCase(metodo)) {
      System.out.println("Conectando no gateway de pagamento (Stripe)...");
      System.out.println("Validando limite do cartão...");
      System.out.println("Cobrando valor no cartão: " + valor);
      System.out.println("Transação CARTAO " + idTransacao + " aprovada.");
    } else if ("BOLETO".equalsIgnoreCase(metodo)) {
      System.out.println("Conectando na API bancária...");
      System.out.println("Gerando código de barras...");
      System.out.println("Registrando boleto no valor de: " + valor);
      System.out.println("Transação BOLETO " + idTransacao + " aguardando pagamento.");
    } else {
      throw new IllegalArgumentException("Método de pagamento desconhecido.");
    }

    H2Database db = new H2Database();
    db.conectar();
    String query = String.format(
        "INSERT INTO transacoes (id, metodo, valor, status) VALUES ('%s', '%s', %s, 'PROCESSADO')", idTransacao, metodo,
        valor.toString());
    db.executarQuery(query);
    db.desconectar();

    ServicoEmail email = new ServicoEmail();
    email.conectarServidorSmtp();
    email.enviar(emailUsuario,
                 "Sua transação " + idTransacao + " no valor de " + valor + " foi processada via " + metodo + ".");
  }
}