package com.ocoelhogabriel.springlab.biblioteca.design_patterns.multas.core;

import com.ocoelhogabriel.springlab.biblioteca.design_patterns.multas.modelo.Devolucao;
import java.math.BigDecimal;

public interface CalculadoraMulta {
    BigDecimal calcular(Devolucao devolucao);
}
