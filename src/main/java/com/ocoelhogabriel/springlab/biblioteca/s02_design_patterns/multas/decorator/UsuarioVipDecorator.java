package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoUsuario;

import java.math.BigDecimal;

public class UsuarioVipDecorator implements CalculadoraMulta {

    private final CalculadoraMulta calculadora;

    public UsuarioVipDecorator(CalculadoraMulta calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        BigDecimal multaPrevia = calculadora.calcular(devolucao);

        if (devolucao.usuario().tipo() == TipoUsuario.VIP && multaPrevia.compareTo(BigDecimal.ZERO) > 0) {
            return multaPrevia.multiply(new BigDecimal("0.5"));
        }
        return multaPrevia;
    }
}
