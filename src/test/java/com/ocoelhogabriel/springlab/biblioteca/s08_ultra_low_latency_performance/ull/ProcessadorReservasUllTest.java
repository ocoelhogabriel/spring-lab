package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.ull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste comparativo simplificado entre alocação massiva vs. zero-allocation.
 * <p>
 * NOTA: Este NÃO é um microbenchmark científico (usar JMH para isso).
 * O objetivo didático é demonstrar a diferença de comportamento de alocação,
 * não medir latência com precisão nanossegundo.
 */
class ProcessadorReservasUllTest {

    private static final int TOTAL_RESERVAS = 1_000_000;

    @Test
    @DisplayName("Anti-pattern: Processador com alocação massiva de objetos")
    void cenarioAlocadorMassivo() {
        ProcessadorReservasAlocador processador = new ProcessadorReservasAlocador();

        long inicio = System.nanoTime();
        for (int i = 0; i < TOTAL_RESERVAS; i++) {
            processador.processarReserva(i, i + 1000, i % 5);
        }
        long fimNanos = System.nanoTime() - inicio;

        assertEquals(TOTAL_RESERVAS, processador.totalProcessadas());

        System.out.printf("""
                ╔══════════════════════════════════════════════════╗
                ║  CENÁRIO: Alocação Massiva (Anti-pattern ULL)   ║
                ║  Reservas: %,d                          ║
                ║  Tempo total: %,d ms                        ║
                ║  ~%,d objetos criados no heap                ║
                ║  Pressão GC: ALTA (Young Gen preenchida)        ║
                ╚══════════════════════════════════════════════════╝
                %n""", TOTAL_RESERVAS, fimNanos / 1_000_000, TOTAL_RESERVAS);

        processador.limpar();
    }

    @Test
    @DisplayName("Padrão ULL: Processador com Zero-Allocation (Object Pool)")
    void cenarioZeroAllocation() {
        ProcessadorReservasZeroAlloc processador = new ProcessadorReservasZeroAlloc(TOTAL_RESERVAS);

        long inicio = System.nanoTime();
        for (int i = 0; i < TOTAL_RESERVAS; i++) {
            processador.processarReserva(i, i + 1000, i % 5);
        }
        long fimNanos = System.nanoTime() - inicio;

        assertEquals(TOTAL_RESERVAS, processador.totalProcessadas());

        // Verifica integridade dos dados escritos nos arrays primitivos
        assertEquals(0, processador.getLivroId(0));
        assertEquals(1000, processador.getUsuarioId(0));
        assertEquals(TOTAL_RESERVAS - 1, processador.getLivroId(TOTAL_RESERVAS - 1));

        System.out.printf("""
                ╔══════════════════════════════════════════════════╗
                ║  CENÁRIO: Zero-Allocation (Padrão ULL)          ║
                ║  Reservas: %,d                          ║
                ║  Tempo total: %,d ms                        ║
                ║  Objetos criados no hot-path: 0                 ║
                ║  Pressão GC: ZERO                               ║
                ╚══════════════════════════════════════════════════╝
                %n""", TOTAL_RESERVAS, fimNanos / 1_000_000);

        processador.limpar();
    }

    @Test
    @DisplayName("Comparativo direto de throughput entre os dois cenários")
    void comparativoDePerformance() {
        ProcessadorReservasAlocador alocador = new ProcessadorReservasAlocador();
        ProcessadorReservasZeroAlloc zeroAlloc = new ProcessadorReservasZeroAlloc(TOTAL_RESERVAS);

        // Warm-up (JIT compilation)
        for (int i = 0; i < 10_000; i++) {
            alocador.processarReserva(i, i, i % 3);
            zeroAlloc.processarReserva(i, i, i % 3);
        }
        alocador.limpar();
        zeroAlloc.limpar();

        // Medição: Alocador
        long t1 = System.nanoTime();
        for (int i = 0; i < TOTAL_RESERVAS; i++) {
            alocador.processarReserva(i, i + 1000, i % 5);
        }
        long tempoAlocadorNs = System.nanoTime() - t1;

        // Medição: Zero-Alloc
        long t2 = System.nanoTime();
        for (int i = 0; i < TOTAL_RESERVAS; i++) {
            zeroAlloc.processarReserva(i, i + 1000, i % 5);
        }
        long tempoZeroAllocNs = System.nanoTime() - t2;

        double ratio = (double) tempoAlocadorNs / tempoZeroAllocNs;

        System.out.printf("""
                ╔══════════════════════════════════════════════════╗
                ║  COMPARATIVO: Alocador vs Zero-Alloc            ║
                ║  Alocador:   %,12d ns (%,d ms)       ║
                ║  Zero-Alloc: %,12d ns (%,d ms)       ║
                ║  Ratio: Zero-Alloc é %.1fx mais rápido          ║
                ╚══════════════════════════════════════════════════╝
                %n""", tempoAlocadorNs, tempoAlocadorNs / 1_000_000,
                tempoZeroAllocNs, tempoZeroAllocNs / 1_000_000, ratio);

        // O Zero-Alloc deve ser consistentemente mais rápido
        assertTrue(tempoZeroAllocNs < tempoAlocadorNs,
                "O processador Zero-Alloc deveria ser mais rápido que o Alocador.");
    }
}
