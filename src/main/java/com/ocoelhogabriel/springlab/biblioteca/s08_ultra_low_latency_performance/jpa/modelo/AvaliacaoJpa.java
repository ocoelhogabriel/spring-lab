package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.modelo;

import jakarta.persistence.*;

/**
 * Entidade JPA filha. Cada acesso a esta coleção em modo LAZY
 * dispara uma query adicional (o "N" do N+1).
 */
@Entity
@Table(name = "s08_avaliacoes")
public class AvaliacaoJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int nota; // 1-5

    @Column(length = 500)
    private String comentario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro_id", nullable = false)
    private LivroJpa livro;

    protected AvaliacaoJpa() {
    }

    public AvaliacaoJpa(int nota, String comentario) {
        this.nota = nota;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public LivroJpa getLivro() {
        return livro;
    }

    void setLivro(LivroJpa livro) {
        this.livro = livro;
    }
}
