package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.ull;

/**
 * Anti-pattern ULL: Processador de Reservas com alocação massiva.
 * <p>
 * Cada chamada a {@link #processarReserva} instancia um novo objeto
 * {@link Reserva},
 * usa tipos Wrapper ({@link Long}, {@link Integer}) e um
 * {@link java.util.ArrayList}
 * interno para acumular resultados. Isso gera pressão constante no Garbage
 * Collector,
 * resultando em pausas imprevisíveis (GC Pauses) que são fatais em cenários
 * ULL.
 */
public class ProcessadorReservasAlocador {

    private final java.util.List<Reserva> reservasProcessadas = new java.util.ArrayList<>();

    /**
     * Wrapper object que será instanciado para cada reserva.
     * Cada instância ocupa ~32-48 bytes no heap (header + fields + padding).
     */
    public record Reserva(Long livroId, Long usuarioId, Integer prioridade, Long timestampNanos) {
    }

    /**
     * Processa uma reserva criando um novo objeto por invocação.
     * Em 1 milhão de chamadas, gera ~40MB de lixo efêmero no Young Generation.
     */
    public void processarReserva(long livroId, long usuarioId, int prioridade) {
        Reserva r = new Reserva(livroId, usuarioId, prioridade, System.nanoTime());
        reservasProcessadas.add(r);
    }

    public int totalProcessadas() {
        return reservasProcessadas.size();
    }

    public void limpar() {
        reservasProcessadas.clear();
    }
}
