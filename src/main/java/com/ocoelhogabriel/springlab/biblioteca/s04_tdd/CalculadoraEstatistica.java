package com.ocoelhogabriel.springlab.biblioteca.s04_tdd;

import java.util.List;

public class CalculadoraEstatistica {
    public double calcularMedia(List<Double> numeros) {
        if (numeros == null || numeros.isEmpty()) return 0.0;
        double soma = numeros.stream().mapToDouble(Double::doubleValue).sum();
        return soma / numeros.size();
    }
}
