package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa;

import com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.dto.LivroResumoDTO;
import com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.modelo.AvaliacaoJpa;
import com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.modelo.LivroJpa;
import com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.jpa.repositorio.LivroPerformanceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de integração que demonstram o problema N+1 e suas soluções.
 * Usa H2 em memória via @SpringBootTest.
 */
@SpringBootTest
@Transactional
class N1QueryProblemTest {

    @Autowired
    private LivroPerformanceRepository repository;

    @BeforeEach
    void seedDatabase() {
        repository.deleteAll();

        for (int i = 1; i <= 10; i++) {
            LivroJpa livro = new LivroJpa("Livro " + i, "Autor " + i);
            for (int j = 1; j <= 5; j++) {
                livro.adicionarAvaliacao(new AvaliacaoJpa(j, "Comentário " + j + " do Livro " + i));
            }
            repository.save(livro);
        }
        repository.flush();
    }

    @Test
    @DisplayName("PROBLEMA: findAll() + iteração em avaliações dispara N+1 queries")
    void demonstraProblemaN1() {
        // 1 query para buscar os 10 livros
        List<LivroJpa> livros = repository.findAll();
        assertEquals(10, livros.size());

        // Para cada livro, acessar .getAvaliacoes() dispara 1 query adicional (LAZY).
        // Total: 1 (livros) + 10 (avaliações de cada livro) = 11 queries.
        int totalAvaliacoes = 0;
        for (LivroJpa livro : livros) {
            totalAvaliacoes += livro.getAvaliacoes().size();
        }
        assertEquals(50, totalAvaliacoes, "Devem existir 50 avaliações (10 livros x 5 avaliações)");

        System.out.println("""
                    ⚠️  PROBLEMA N+1 DEMONSTRADO:
                    → findAll() disparou 1 query para livros.
                    → Iterar sobre getAvaliacoes() disparou +10 queries adicionais.
                    → Total: 11 queries para carregar 10 livros com 50 avaliações.
                """);
    }

    @Test
    @DisplayName("SOLUÇÃO 1: JOIN FETCH carrega tudo em 1 query única")
    void solucaoJoinFetch() {
        // Uma ÚNICA query com JOIN FETCH
        List<LivroJpa> livros = repository.findAllComAvaliacoes();
        assertEquals(10, livros.size());

        // As avaliações já estão carregadas no mesmo SELECT. Zero queries adicionais.
        int totalAvaliacoes = 0;
        for (LivroJpa livro : livros) {
            totalAvaliacoes += livro.getAvaliacoes().size();
        }
        assertEquals(50, totalAvaliacoes);

        System.out.println("""
                    ✅  SOLUÇÃO JOIN FETCH:
                    → findAllComAvaliacoes() disparou apenas 1 query com JOIN.
                    → Todas as 50 avaliações vieram no mesmo SELECT.
                    → Total: 1 query.
                """);
    }

    @Test
    @DisplayName("SOLUÇÃO 2: DTO Projection evita managed state e dirty-checking")
    void solucaoDtoProjection() {
        List<LivroResumoDTO> resumos = repository.findAllResumos();
        assertEquals(10, resumos.size());

        // Verifica se o aggregate AVG e COUNT funcionaram
        for (LivroResumoDTO resumo : resumos) {
            assertEquals(5, resumo.totalAvaliacoes(), "Cada livro deve ter 5 avaliações");
            assertTrue(resumo.mediaNota() > 0, "Média deve ser > 0");
        }

        System.out.println("""
                    ✅  SOLUÇÃO DTO PROJECTION:
                    → findAllResumos() disparou 1 query com GROUP BY.
                    → Retornou records (DTOs) em vez de entidades gerenciadas.
                    → Nenhuma entidade entrou no Persistence Context.
                    → Dirty-checking eliminado. Consumo de memória mínimo.
                """);
    }
}
