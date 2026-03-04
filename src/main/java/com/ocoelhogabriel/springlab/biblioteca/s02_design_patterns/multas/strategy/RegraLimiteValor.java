package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;

import java.math.BigDecimal;

public class RegraLimiteValor implements RegraCalculoMulta {
    @Override
    public BigDecimal aplicar(Devolucao devolucao, BigDecimal multaAtual) {
        if (multaAtual.compareTo(devolucao.livro().valorMapeado()) > 0) {
            return devolucao.livro().valorMapeado();
        }
        return multaAtual;
    }
}
