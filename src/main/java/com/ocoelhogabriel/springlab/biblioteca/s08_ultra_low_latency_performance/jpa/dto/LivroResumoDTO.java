package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.dto;

/**
 * DTO Projection para leitura rápida (read-only).
 * <p>
 * Ao utilizar projeções baseadas em interface ou record,
 * o Hibernate NÃO coloca a entidade no Persistence Context (Managed State),
 * reduzindo drasticamente o consumo de memória e eliminando o dirty-checking.
 * Ideal para operações massivas de listagem/relatório.
 */
public record LivroResumoDTO(Long id, String titulo, String autor, long totalAvaliacoes, double mediaNota) {
}
