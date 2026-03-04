package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.bad_practice;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoLivro;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoUsuario;

import java.math.BigDecimal;

public class CalculadoraMultaProcedural implements CalculadoraMulta {

    private static final BigDecimal MULTA_DIARIA = new BigDecimal("2.00");

    @Override
    public BigDecimal calcular(Devolucao devolucao) {
        if (devolucao.diasAtraso() <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal multaTotal = MULTA_DIARIA.multiply(BigDecimal.valueOf(devolucao.diasAtraso()));

        if (devolucao.livro().tipo() == TipoLivro.RARO) {
            multaTotal = multaTotal.multiply(BigDecimal.valueOf(2));
        }

        if (devolucao.usuario().tipo() == TipoUsuario.VIP) {
            multaTotal = multaTotal.multiply(new BigDecimal("0.5"));
        }

        if (multaTotal.compareTo(devolucao.livro().valorMapeado()) > 0) {
            multaTotal = devolucao.livro().valorMapeado();
        }

        return multaTotal;
    }
}
