package com.ocoelhogabriel.springlab.biblioteca.s04_tdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes escritos PRIMEIRO (TDD) para o ValidadorIsbn.
 * Cada @Test corresponde a um passo do ciclo Red → Green → Refactor.
 * <p>
 * Passo 1 (Red): Escrever o teste que falha.
 * Passo 2 (Green): Implementar o mínimo para passar.
 * Passo 3 (Refactor): Limpar o código sem quebrar testes.
 */
class ValidadorIsbnTest {

    private final ValidadorIsbn validador = new ValidadorIsbn();

    // ==================== Passo 1: Rejeitar entradas inválidas
    // ====================
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("TDD Red→Green: Deve rejeitar ISBN nulo ou vazio")
    void deveRejeitarNuloOuVazio(String isbn) {
        assertFalse(validador.validar(isbn));
    }

    @ParameterizedTest
    @ValueSource(strings = { "123", "12345678901234", "abc" })
    @DisplayName("TDD Red→Green: Deve rejeitar tamanho incorreto ou não-numérico")
    void deveRejeitarTamanhoIncorretoOuNaoNumerico(String isbn) {
        assertFalse(validador.validar(isbn));
    }

    // ==================== Passo 2: Aceitar ISBNs válidos ====================
    @Test
    @DisplayName("TDD Green: Deve aceitar ISBN-13 válido (978-3-16-148410-0)")
    void deveAceitarIsbnValidoComHifen() {
        assertTrue(validador.validar("978-3-16-148410-0"));
    }

    @Test
    @DisplayName("TDD Green: Deve aceitar ISBN-13 válido sem hífen")
    void deveAceitarIsbnValidoSemHifen() {
        assertTrue(validador.validar("9783161484100"));
    }

    @Test
    @DisplayName("TDD Green: Deve aceitar ISBN do Clean Code")
    void deveAceitarIsbnCleanCode() {
        assertTrue(validador.validar("978-0-13-235088-4"));
    }

    // ==================== Passo 3: Rejeitar checksum inválido ====================
    @Test
    @DisplayName("TDD Red→Green: Deve rejeitar ISBN com checksum incorreto")
    void deveRejeitarChecksumIncorreto() {
        // Último dígito alterado de 0 para 1
        assertFalse(validador.validar("9783161484101"));
    }
}
