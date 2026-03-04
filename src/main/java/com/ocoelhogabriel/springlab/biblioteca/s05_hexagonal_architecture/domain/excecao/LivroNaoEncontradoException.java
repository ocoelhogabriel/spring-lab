package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.excecao;

public class LivroNaoEncontradoException extends RuntimeException {
    public LivroNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
