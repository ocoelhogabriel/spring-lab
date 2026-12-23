package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.modelo;

/**
 * Value Object representando um empréstimo no domínio.
 */
public record Emprestimo(
        String id,
        String livroIsbn,
        String tituloLivro,
        String usuarioId,
        String nomeUsuario,
        String emailUsuario) {
    public Emprestimo {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID do empréstimo é obrigatório.");
        if (livroIsbn == null || livroIsbn.isBlank())
            throw new IllegalArgumentException("ISBN é obrigatório.");
    }
}
