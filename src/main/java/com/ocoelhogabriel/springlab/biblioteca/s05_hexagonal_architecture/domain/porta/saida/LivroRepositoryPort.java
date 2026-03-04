package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.saida;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;

import java.util.Optional;

public interface LivroRepositoryPort {
    Livro salvar(Livro livro);

    Optional<Livro> buscarPorIsbn(String isbn);
}
