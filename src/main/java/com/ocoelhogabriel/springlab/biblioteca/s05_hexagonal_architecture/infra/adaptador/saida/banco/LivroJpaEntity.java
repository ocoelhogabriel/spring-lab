package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.saida.banco;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class LivroJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String isbn;

    @Column(nullable = false)
    private String titulo;

    // Simplificando autores como uma string delimitada para focar na arquitetura
    // hexagonal
    @Column(nullable = false)
    private String autores;

    public LivroJpaEntity() {
    }

    public LivroJpaEntity(String isbn, String titulo, String autores) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autores = autores;
    }

    public Long getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutores() {
        return autores;
    }
}
