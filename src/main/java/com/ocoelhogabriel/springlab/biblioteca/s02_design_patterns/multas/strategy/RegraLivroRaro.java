package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoLivro;

import java.math.BigDecimal;

public class RegraLivroRaro implements RegraCalculoMulta {
    @Override
    public BigDecimal aplicar(Devolucao devolucao, BigDecimal multaAtual) {
        if (devolucao.livro().tipo() == TipoLivro.RARO) {
            return multaAtual.multiply(BigDecimal.valueOf(2));
        }
        return multaAtual;
    }
}
