package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.proccess_pagaments.refactory;

import java.math.*;
import java.util.*;
import java.util.stream.*;

/**
 * Caso de Uso central para orquestrar o processamento de pagamentos.
 * <p>
 * Padrões/Conceitos: - <b>Dependency Injection (Inversão de Controle -
 * IoC)</b>: Todas as dependências (Banco,
 * Notificador, Estratégias) são injetadas pelo construtor, deixando esta classe
 * focada apenas no negócio. - <b>Single
 * Responsibility Principle (SOLID)</b>: Concentra-se na sequência e coordenação
 * das regras de negócio do pagamento. -
 * <b>Dependency Inversion Principle (SOLID)</b>: Depende apenas de abstrações
 * ({@link TransacaoRepository},
 * {@link Notificar}, {@link EstrategiaPagamento}) e não de implementações
 * concretas como BD ou STMP. - <b>Open/Closed
 * Principle (SOLID)</b>: Novo tipo de pagamento não altera o fluxo principal
 * desta classe, bastando adicionar a nova
 * estratégia no momento da injeção.
 */
public class ProcessadorPagamento {

  private final TransacaoRepository transacaoRepository;
  private final Notificar notificador;
  private final Map<TipoPagamento, EstrategiaPagamento> estrategias;

  public ProcessadorPagamento(TransacaoRepository transacaoRepository, Notificar notificador,
      Set<EstrategiaPagamento> estrategiasList) {
    this.transacaoRepository = transacaoRepository;
    this.notificador = notificador;
    this.estrategias = estrategiasList.stream().collect(Collectors.toMap(EstrategiaPagamento::getTipoMetodo, e -> e));
  }

  /**
   * Processa o pagamento delegando para a estratégia correta, salva o estado e
   * notifica o usuário.
   *
   * @param tipo         O tipo de pagamento (via enum).
   * @param valor        O valor monetário associado ao pagamento.
   * @param destinatario Destinatário para receber a notificação sobre a
   *                     transação.
   */
  public void processar(TipoPagamento tipo, BigDecimal valor, String destinatario) {
    EstrategiaPagamento estrategia = estrategias.get(tipo);
    if (estrategia == null) {
      throw new IllegalArgumentException("Tipo de pagamento não suportado: " + tipo);
    }

    Transacao transacao = new Transacao(UUID.randomUUID().toString(), tipo.name(), valor, StatusPagamento.PROCESSANDO);

    try {
      estrategia.processar(transacao);

      // Atualiza o status para concluído usando o método de imutabilidade criado no
      // record
      transacao = transacao.withStatus(StatusPagamento.CONCLUIDO);
      transacaoRepository.salvar(transacao);

      String mensagem = String.format("Sua transação %s no valor de %s foi processada via %s.", transacao.id(),
          transacao.valor(), transacao.metodo());
      notificador.enviarNotificacao(destinatario, mensagem);

    } catch (Exception e) {
      // Atualiza o status para falhou usando o método de imutabilidade caso a
      // estratégia dispare erro
      transacao = transacao.withStatus(StatusPagamento.FALHOU);
      transacaoRepository.salvar(transacao);

      String mensagemFalha = String.format("Sua transação %s no valor de %s via %s falhou. Motivo: %s", transacao.id(),
          transacao.valor(), transacao.metodo(), e.getMessage());
      notificador.enviarNotificacao(destinatario, mensagemFalha);
      throw e;
    }
  }
}
