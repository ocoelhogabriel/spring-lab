package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo;

import java.util.Collections;
import java.util.List;

public class Livro {
    private String isbn;
    private String titulo;
    private List<Autor> autores;

    public Livro(String isbn, String titulo, List<Autor> autores) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN é obrigatório.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título é obrigatório.");
        }
        if (autores == null || autores.isEmpty()) {
            throw new IllegalArgumentException("O livro deve possuir pelo menos um autor.");
        }
        this.isbn = isbn;
        this.titulo = titulo;
        this.autores = autores;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Autor> getAutores() {
        return Collections.unmodifiableList(autores);
    }
}
