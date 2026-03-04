package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;

import java.math.BigDecimal;

public class LimiteValorDecorator implements CalculadoraMulta {

    private final CalculadoraMulta calculadora;

    public LimiteValorDecorator(CalculadoraMulta calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        BigDecimal multaPrevia = calculadora.calcular(devolucao);

        if (multaPrevia.compareTo(devolucao.livro().valorMapeado()) > 0) {
            return devolucao.livro().valorMapeado();
        }
        return multaPrevia;
    }
}
