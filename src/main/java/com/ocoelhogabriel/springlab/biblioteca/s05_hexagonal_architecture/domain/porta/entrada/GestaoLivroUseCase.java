package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.entrada;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;

public interface GestaoLivroUseCase {
    Livro registrarNovoLivro(Livro livro);

    Livro consultarPorIsbn(String isbn);
}
