package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.evento;

import java.time.Instant;

/**
 * Domain Event imutável gerado quando um empréstimo é realizado.
 * Pertence exclusivamente ao Core Domain — sem dependências de framework.
 */
public record EmprestimoRealizadoEvent(
        String emprestimoId,
        String livroIsbn,
        String tituloLivro,
        String usuarioId,
        String nomeUsuario,
        String emailUsuario,
        Instant dataEmprestimo) {
    public EmprestimoRealizadoEvent {
        if (emprestimoId == null || emprestimoId.isBlank()) {
            throw new IllegalArgumentException("ID do empréstimo é obrigatório.");
        }
        if (livroIsbn == null || livroIsbn.isBlank()) {
            throw new IllegalArgumentException("ISBN do livro é obrigatório.");
        }
    }
}
