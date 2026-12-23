package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode;

import com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid.DipExemplo.*;
import com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid.OcpExemplo;
import com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid.OcpExemplo.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários puros (sem Spring) que validam os exemplos de SOLID.
 */
class SolidExemplosTest {

    // ==================== OCP Tests ====================
    @Test
    @DisplayName("OCP: Calculadora com regras polimórficas deve aplicar desconto correto")
    void ocpCalculadoraDeveAplicarDescontoEstudante() {
        var regras = List.<OcpExemplo.RegraDesconto>of(
                new DescontoEstudante(), new DescontoProfessor(), new DescontoIdoso());
        var calc = new CalculadoraDescontoOcp(regras);

        BigDecimal desconto = calc.calcularDesconto("ESTUDANTE", BigDecimal.valueOf(100));
        assertEquals(0, BigDecimal.valueOf(20.0).compareTo(desconto));
    }

    @Test
    @DisplayName("OCP: Tipo desconhecido deve retornar zero sem alterar código existente")
    void ocpTipoDesconhecidoDeveRetornarZero() {
        var regras = List.<OcpExemplo.RegraDesconto>of(
                new DescontoEstudante(), new DescontoProfessor());
        var calc = new CalculadoraDescontoOcp(regras);

        BigDecimal desconto = calc.calcularDesconto("FUNCIONARIO", BigDecimal.valueOf(100));
        assertEquals(0, BigDecimal.ZERO.compareTo(desconto));
    }

    // ==================== DIP Tests ====================
    @Test
    @DisplayName("DIP: Notificador com canal fixo deve funcionar com qualquer canal injetado")
    void dipNotificadorDeveUsarCanalInjetado() {
        List<String> mensagensCapturadas = new ArrayList<>();
        CanalNotificacao stubCanal = (dest, msg) -> mensagensCapturadas.add(dest + ":" + msg);

        var notificador = new NotificadorAtrasoDip(stubCanal);
        String resultado = notificador.notificar("joao@lib.com", "Clean Code");

        assertEquals(1, mensagensCapturadas.size());
        assertTrue(mensagensCapturadas.get(0).contains("Clean Code"));
        assertTrue(resultado.contains("atraso"));
    }

    // ==================== DIP Multi-Canal Tests ====================
    @Test
    @DisplayName("DIP Multi-Canal: Deve selecionar o canal correto por invocação")
    void dipMultiCanalDeveUsarCanalEscolhido() {
        List<String> emailLog = new ArrayList<>();
        List<String> smsLog = new ArrayList<>();

        var canais = java.util.Map.<TipoCanal, CanalNotificacao>of(
                TipoCanal.EMAIL, (dest, msg) -> emailLog.add(msg),
                TipoCanal.SMS, (dest, msg) -> smsLog.add(msg));

        var notificador = new NotificadorMultiCanal(canais);

        // Primeira notificação via EMAIL
        notificador.notificar("joao@lib.com", "Clean Code", TipoCanal.EMAIL);
        assertEquals(1, emailLog.size());
        assertEquals(0, smsLog.size());

        // Segunda notificação via SMS
        notificador.notificar("+5511999", "DDD Book", TipoCanal.SMS);
        assertEquals(1, emailLog.size());
        assertEquals(1, smsLog.size());
        assertTrue(smsLog.get(0).contains("DDD Book"));
    }

    @Test
    @DisplayName("DIP Multi-Canal: Canal não registrado deve lançar exceção")
    void dipMultiCanalDeveLancarExcecaoParaCanalNaoRegistrado() {
        var canais = java.util.Map.<TipoCanal, CanalNotificacao>of(
                TipoCanal.EMAIL, (dest, msg) -> {
                });
        var notificador = new NotificadorMultiCanal(canais);

        assertThrows(IllegalArgumentException.class, () -> notificador.notificar("user", "Livro X", TipoCanal.PUSH));
    }
}
