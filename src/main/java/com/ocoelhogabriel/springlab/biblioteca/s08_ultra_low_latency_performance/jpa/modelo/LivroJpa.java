package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade JPA que demonstra o lado "parent" de um @OneToMany.
 * O carregamento LAZY padrão é o gatilho do problema N+1.
 */
@Entity
@Table(name = "s08_livros")
public class LivroJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String autor;

    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AvaliacaoJpa> avaliacoes = new ArrayList<>();

    protected LivroJpa() {
    }

    public LivroJpa(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void adicionarAvaliacao(AvaliacaoJpa avaliacao) {
        avaliacoes.add(avaliacao);
        avaliacao.setLivro(this);
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public List<AvaliacaoJpa> getAvaliacoes() {
        return avaliacoes;
    }
}
