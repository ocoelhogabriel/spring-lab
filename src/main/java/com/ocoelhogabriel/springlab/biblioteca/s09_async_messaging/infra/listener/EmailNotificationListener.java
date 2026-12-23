package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.infra.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Consumer AMQP que escuta a fila de notificações de empréstimo
 * e simula o envio de um e-mail de confirmação.
 * <p>
 * Em produção, injetaria um serviço de e-mail real (SendGrid, SES, SMTP).
 * Aqui, apenas logamos para demonstrar o desacoplamento temporal:
 * o produtor (EmprestimoService) já finalizou há muito tempo quando
 * este listener processa a mensagem.
 */
@Component
public class EmailNotificationListener {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationListener.class);

    @RabbitListener(queues = "emprestimo.notificacao.email")
    public void onEmprestimoRealizado(String mensagem) {
        log.info("[EMAIL] Mensagem recebida da fila. Simulando envio de e-mail...");
        log.info("[EMAIL] Conteúdo do evento: {}", mensagem);

        // Simula processamento assíncrono (envio de e-mail)
        log.info("[EMAIL] ✅ E-mail de confirmação de empréstimo enviado com sucesso (simulado).");
    }
}
