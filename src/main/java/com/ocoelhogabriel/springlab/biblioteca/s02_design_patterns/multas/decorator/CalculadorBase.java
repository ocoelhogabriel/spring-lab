package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;

import java.math.BigDecimal;

public class CalculadorBase implements CalculadoraMulta {

    private static final BigDecimal MULTA_DIARIA = new BigDecimal("2.00");

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        if (devolucao.diasAtraso() <= 0) {
            return BigDecimal.ZERO;
        }
        return MULTA_DIARIA.multiply(BigDecimal.valueOf(devolucao.diasAtraso()));
    }
}
