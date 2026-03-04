package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.application.servico;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.excecao.LivroNaoEncontradoException;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.entrada.GestaoLivroUseCase;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.saida.LivroRepositoryPort;

public class GestaoLivroService implements GestaoLivroUseCase {

    private final LivroRepositoryPort repositoryPort;

    public GestaoLivroService(LivroRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public Livro registrarNovoLivro(Livro livro) {
        // Regras de negócio puras podem ser validadas aqui
        return repositoryPort.salvar(livro);
    }

    @Override
    public Livro consultarPorIsbn(String isbn) {
        return repositoryPort.buscarPorIsbn(isbn)
                .orElseThrow(() -> new LivroNaoEncontradoException("Livro não encontrado para o ISBN: " + isbn));
    }
}
