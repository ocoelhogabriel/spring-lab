package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;

import java.math.BigDecimal;
import java.util.List;

public class CalculadoraMultaStrategy implements CalculadoraMulta {

    private static final BigDecimal MULTA_DIARIA = new BigDecimal("2.00");
    private final List<RegraCalculoMulta> regras;

    public CalculadoraMultaStrategy(List<RegraCalculoMulta> regras) {
        this.regras = regras;
    }

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        if (devolucao.diasAtraso() <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal multa = MULTA_DIARIA.multiply(BigDecimal.valueOf(devolucao.diasAtraso()));

        for (RegraCalculoMulta regra : regras) {
            multa = regra.aplicar(devolucao, multa);
        }

        return multa;
    }
}
