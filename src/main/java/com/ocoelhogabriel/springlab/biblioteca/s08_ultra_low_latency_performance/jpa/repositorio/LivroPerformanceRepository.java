package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.repositorio;

import com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.modelo.LivroJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório que demonstra 3 abordagens de carregamento:
 * <ol>
 * <li>{@link #findAll()} - LAZY padrão (dispara N+1)</li>
 * <li>{@link #findAllComAvaliacoes()} - JOIN FETCH (1 query)</li>
 * <li>{@link #findAllResumos()} - DTO Projection (sem managed state)</li>
 * </ol>
 */
@Repository
public interface LivroPerformanceRepository extends JpaRepository<LivroJpa, Long> {

    // =====================================================================
    // SOLUÇÃO 1: JOIN FETCH - carrega tudo numa única query SQL.
    // =====================================================================
    @Query("SELECT DISTINCT l FROM LivroJpa l JOIN FETCH l.avaliacoes")
    List<LivroJpa> findAllComAvaliacoes();

    // =====================================================================
    // SOLUÇÃO 2: DTO Projection via JPQL com aggregate functions.
    // =====================================================================
    @Query("""
                SELECT new com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.dto.LivroResumoDTO(
                    l.id, l.titulo, l.autor, COUNT(a), COALESCE(AVG(a.nota), 0.0)
                )
                FROM LivroJpa l LEFT JOIN l.avaliacoes a
                GROUP BY l.id, l.titulo, l.autor
            """)
    List<com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.dto.LivroResumoDTO> findAllResumos();
}
