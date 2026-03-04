package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Autor;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LivroDomainTest {

    @Test
    @DisplayName("Deve criar um livro de domínio com sucesso")
    void deveCriarLivroComSucesso() {
        Livro livro = new Livro("12345", "Clean Architecture", List.of(new Autor("Robert C. Martin")));

        assertEquals("12345", livro.getIsbn());
        assertEquals("Clean Architecture", livro.getTitulo());
        assertEquals(1, livro.getAutores().size());
        assertEquals("Robert C. Martin", livro.getAutores().get(0).nome());
    }

    @Test
    @DisplayName("Não deve permitir livro sem autores")
    void naoDevePermitirLivroSemAutores() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Livro("123", "Titulo", List.of()));
        assertEquals("O livro deve possuir pelo menos um autor.", exception.getMessage());
    }
}
