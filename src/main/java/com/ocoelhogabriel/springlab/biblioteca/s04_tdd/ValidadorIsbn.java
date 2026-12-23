package com.ocoelhogabriel.springlab.biblioteca.s04_tdd;

/**
 * Validador de ISBN-13 desenvolvido via TDD (Red → Green → Refactor).
 * <p>
 * Demonstra o ciclo TDD: O teste foi escrito PRIMEIRO (ver ValidadorIsbnTest),
 * e esta classe foi implementada incrementalmente para fazer cada teste passar.
 * <p>
 * Algoritmo ISBN-13:
 * 1. Deve ter exatamente 13 dígitos
 * 2. Soma ponderada: posições ímpares peso 1, pares peso 3
 * 3. Checksum: (10 - (soma % 10)) % 10 == último dígito
 */
public class ValidadorIsbn {

    public boolean validar(String isbn) {
        if (isbn == null)
            return false;

        String limpo = isbn.replace("-", "").replace(" ", "");

        if (limpo.length() != 13)
            return false;
        if (!limpo.chars().allMatch(Character::isDigit))
            return false;

        int soma = 0;
        for (int i = 0; i < 12; i++) {
            int digito = Character.getNumericValue(limpo.charAt(i));
            soma += (i % 2 == 0) ? digito : digito * 3;
        }

        int checksum = (10 - (soma % 10)) % 10;
        int ultimoDigito = Character.getNumericValue(limpo.charAt(12));

        return checksum == ultimoDigito;
    }
}
