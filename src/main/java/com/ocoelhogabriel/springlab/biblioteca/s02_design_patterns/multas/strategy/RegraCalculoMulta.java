package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import java.math.BigDecimal;

public interface RegraCalculoMulta {
    BigDecimal aplicar(Devolucao devolucao, BigDecimal multaAtual);
}
