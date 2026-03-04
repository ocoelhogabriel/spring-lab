package com.ocoelhogabriel.springlab.biblioteca.design_patterns.multas.modelo;

import java.math.BigDecimal;

public record Livro(String titulo, TipoLivro tipo, BigDecimal valorMapeado) {
}
