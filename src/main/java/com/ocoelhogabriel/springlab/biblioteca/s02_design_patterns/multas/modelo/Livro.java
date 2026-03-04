package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo;

import java.math.BigDecimal;

public record Livro(String titulo, TipoLivro tipo, BigDecimal valorMapeado) {
}
