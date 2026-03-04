package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo;

public record Autor(String nome) {
    public Autor {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do autor não pode ser vazio.");
        }
    }
}
