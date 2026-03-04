package com.ocoelhogabriel.springlab.biblioteca.s08_ultra_low_latency_performance.ull;

/**
 * Padrão ULL: Processador de Reservas com Zero-Allocation em hot-path.
 * <p>
 * Utiliza o padrão Object Pool pré-alocado com arrays de tipos primitivos.
 * Toda a memória é alocada no arranque (warm-up phase). Durante o processamento
 * em tempo real, NENHUM objeto é criado (nenhum {@code new}), eliminando
 * completamente a pressão sobre o Garbage Collector.
 * <p>
 * Trade-off: Perde-se legibilidade, imutabilidade e princípios SOLID em
 * troca de latência determinística (sub-microssegundo por operação).
 */
public class ProcessadorReservasZeroAlloc {

    // Pool pré-alocado de arrays primitivos (warm-up)
    private final long[] livroIds;
    private final long[] usuarioIds;
    private final int[] prioridades;
    private final long[] timestamps;
    private final int capacidade;
    private int cursor;

    /**
     * Pré-aloca toda a memória necessária no arranque.
     * Este é o ÚNICO momento em que alocação ocorre.
     *
     * @param capacidade número máximo de reservas suportadas sem realloc
     */
    public ProcessadorReservasZeroAlloc(int capacidade) {
        this.capacidade = capacidade;
        this.livroIds = new long[capacidade];
        this.usuarioIds = new long[capacidade];
        this.prioridades = new int[capacidade];
        this.timestamps = new long[capacidade];
        this.cursor = 0;
    }

    /**
     * Processa uma reserva SEM alocar objetos.
     * Apenas escreve em posições pré-alocadas dos arrays primitivos.
     * Custo: ~2-5 nanossegundos por chamada (write to L1 cache line).
     */
    public void processarReserva(long livroId, long usuarioId, int prioridade) {
        if (cursor >= capacidade) {
            // Em sistemas ULL reais, entra-se em modo de backpressure ou ring-buffer wrap.
            // Para simplificação, fazemos wrap-around.
            cursor = 0;
        }
        livroIds[cursor] = livroId;
        usuarioIds[cursor] = usuarioId;
        prioridades[cursor] = prioridade;
        timestamps[cursor] = System.nanoTime();
        cursor++;
    }

    public int totalProcessadas() {
        return cursor;
    }

    /**
     * Reseta o cursor sem desalocar memória.
     * Os arrays continuam alocados e reutilizáveis.
     */
    public void limpar() {
        cursor = 0;
        // Não zeramos os arrays: seria uma operação O(n) desnecessária.
        // Os dados antigos serão simplesmente sobrescritos.
    }

    // Acessores para leitura direta (sem criar objetos intermediários)
    public long getLivroId(int index) {
        return livroIds[index];
    }

    public long getUsuarioId(int index) {
        return usuarioIds[index];
    }

    public int getPrioridade(int index) {
        return prioridades[index];
    }

    public long getTimestamp(int index) {
        return timestamps[index];
    }
}
