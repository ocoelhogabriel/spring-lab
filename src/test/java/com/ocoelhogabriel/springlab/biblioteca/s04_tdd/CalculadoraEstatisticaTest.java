package com.ocoelhogabriel.springlab.biblioteca.s04_tdd;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraEstatisticaTest {

    @Test
    void deveriaCalcularMedia() {
        CalculadoraEstatistica calc = new CalculadoraEstatistica();
        double media = calc.calcularMedia(List.of(10.0, 20.0, 30.0));
        assertEquals(20.0, media);
    }

    @Test
    void deveriaRetornarZeroListaVazia() {
        CalculadoraEstatistica calc = new CalculadoraEstatistica();
        double media = calc.calcularMedia(List.of());
        assertEquals(0.0, media);
    }
}
