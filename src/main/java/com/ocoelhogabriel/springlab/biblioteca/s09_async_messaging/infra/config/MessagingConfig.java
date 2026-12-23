package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.infra.config;

import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.porta.saida.EventPublisherPort;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.servico.EmprestimoService;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração Spring que:
 * 1. Declara a topologia AMQP (Exchange, Queue, Binding).
 * 2. Ensina o Spring a instanciar o serviço de domínio puro.
 */
@Configuration
public class MessagingConfig {

    static final String EXCHANGE_NAME = "biblioteca.emprestimos";
    static final String QUEUE_NAME = "emprestimo.notificacao.email";
    static final String ROUTING_KEY = "emprestimo.realizado";

    @Bean
    public TopicExchange emprestimoExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue emailNotificacaoQueue() {
        return QueueBuilder.durable(QUEUE_NAME).build();
    }

    @Bean
    public Binding bindingEmailQueue(Queue emailNotificacaoQueue, TopicExchange emprestimoExchange) {
        return BindingBuilder.bind(emailNotificacaoQueue).to(emprestimoExchange).with(ROUTING_KEY);
    }

    @Bean
    public EmprestimoService emprestimoService(EventPublisherPort eventPublisher) {
        return new EmprestimoService(eventPublisher);
    }
}
