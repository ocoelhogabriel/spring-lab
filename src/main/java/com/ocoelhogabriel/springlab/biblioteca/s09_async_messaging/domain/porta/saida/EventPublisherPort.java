package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.porta.saida;

import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.evento.EmprestimoRealizadoEvent;

/**
 * Porta de saída (Hexagonal) para publicação de eventos de domínio.
 * O Core Domain conhece APENAS esta interface.
 * A implementação concreta (RabbitMQ, Kafka, SQS) vive na infraestrutura.
 */
public interface EventPublisherPort {

    /**
     * Publica o evento de empréstimo de forma assíncrona.
     * Implementações devem ser resilientes: falhas de publicação
     * NÃO devem derrubar o fluxo principal de empréstimo.
     */
    void publicar(EmprestimoRealizadoEvent evento);
}
