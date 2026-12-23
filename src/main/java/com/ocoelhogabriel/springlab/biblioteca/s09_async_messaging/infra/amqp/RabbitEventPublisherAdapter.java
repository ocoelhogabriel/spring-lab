package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.infra.amqp;

import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.evento.EmprestimoRealizadoEvent;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.porta.saida.EventPublisherPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Adaptador de infraestrutura que implementa a porta de saída do domínio.
 * Publica o Domain Event numa exchange RabbitMQ.
 * <p>
 * Design Resiliente: Se o RabbitMQ estiver indisponível,
 * a exceção é capturada e logada. O fluxo principal de empréstimo
 * NÃO é interrompido (desacoplamento temporal).
 */
@Component
public class RabbitEventPublisherAdapter implements EventPublisherPort {

    private static final Logger log = LoggerFactory.getLogger(RabbitEventPublisherAdapter.class);
    static final String EXCHANGE_NAME = "biblioteca.emprestimos";
    static final String ROUTING_KEY = "emprestimo.realizado";

    private final RabbitTemplate rabbitTemplate;

    public RabbitEventPublisherAdapter(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publicar(EmprestimoRealizadoEvent evento) {
        try {
            rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY, evento.toString());
            log.info("[AMQP] Evento publicado com sucesso: emprestimoId={}, livro={}",
                    evento.emprestimoId(), evento.tituloLivro());
        } catch (AmqpException e) {
            // Design Resiliente: RabbitMQ fora do ar não derruba o empréstimo.
            // Em produção, pode-se combinar com um Outbox Pattern ou Dead Letter Queue.
            log.error("[AMQP] Falha ao publicar evento de empréstimo. " +
                    "O empréstimo foi realizado mas a notificação ficou pendente. " +
                    "emprestimoId={}, erro={}", evento.emprestimoId(), e.getMessage());
        }
    }
}
