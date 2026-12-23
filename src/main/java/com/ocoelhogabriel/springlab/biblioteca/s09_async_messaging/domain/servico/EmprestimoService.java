package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.servico;

import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.evento.EmprestimoRealizadoEvent;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.modelo.Emprestimo;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.porta.saida.EventPublisherPort;

import java.time.Instant;

/**
 * Serviço de domínio puro (sem anotações Spring).
 * Orquestra a realização do empréstimo e dispara o Domain Event
 * através da porta de saída.
 */
public class EmprestimoService {

    private final EventPublisherPort eventPublisher;

    public EmprestimoService(EventPublisherPort eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Realiza o empréstimo e publica o evento de domínio.
     * O fluxo principal (empréstimo) é síncrono.
     * A publicação do evento é fire-and-forget (falha não bloqueia).
     */
    public Emprestimo realizarEmprestimo(Emprestimo emprestimo) {
        // Aqui residiriam regras de negócio complexas:
        // - Verificar se o exemplar está disponível
        // - Verificar se o usuário não excedeu o limite de empréstimos
        // - Registrar a data de devolução prevista

        EmprestimoRealizadoEvent evento = new EmprestimoRealizadoEvent(
                emprestimo.id(),
                emprestimo.livroIsbn(),
                emprestimo.tituloLivro(),
                emprestimo.usuarioId(),
                emprestimo.nomeUsuario(),
                emprestimo.emailUsuario(),
                Instant.now());

        eventPublisher.publicar(evento);

        return emprestimo;
    }
}
