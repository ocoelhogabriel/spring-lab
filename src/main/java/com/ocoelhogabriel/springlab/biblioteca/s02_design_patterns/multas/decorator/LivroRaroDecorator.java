package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoLivro;

import java.math.BigDecimal;

public class LivroRaroDecorator implements CalculadoraMulta {

    private final CalculadoraMulta calculadora;

    public LivroRaroDecorator(CalculadoraMulta calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        BigDecimal multaBase = calculadora.calcular(devolucao);

        if (devolucao.livro().tipo() == TipoLivro.RARO && multaBase.compareTo(BigDecimal.ZERO) > 0) {
            return multaBase.multiply(BigDecimal.valueOf(2));
        }
        return multaBase;
    }
}
