package com.ocoelhogabriel.springlab.biblioteca.design_patterns.multas;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.bad_practice.CalculadoraMultaProcedural;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.core.CalculadoraMulta;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator.CalculadorBase;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator.LimiteValorDecorator;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator.LivroRaroDecorator;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.decorator.UsuarioVipDecorator;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Livro;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoLivro;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoUsuario;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Usuario;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy.CalculadoraMultaStrategy;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy.RegraLimiteValor;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy.RegraLivroRaro;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy.RegraUsuarioVip;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraMultaTest {

    private CalculadoraMulta procedural;
    private CalculadoraMulta strategy;
    private CalculadoraMulta decorator;

    private Usuario usuarioPadrao;
    private Usuario usuarioVip;

    private Livro livroPadrao;
    private Livro livroRaro;
    private Livro livroBarato;

    @BeforeEach
    void setUp() {
        // Inicializar Instâncias
        procedural = new CalculadoraMultaProcedural();

        strategy = new CalculadoraMultaStrategy(List.of(
                new RegraLivroRaro(),
                new RegraUsuarioVip(),
                new RegraLimiteValor()));

        // A montagem de Decorators é de dentro para fora
        decorator = new LimiteValorDecorator(
                new UsuarioVipDecorator(
                        new LivroRaroDecorator(
                                new CalculadorBase())));

        // Dados base
        usuarioPadrao = new Usuario("João", TipoUsuario.PADRAO);
        usuarioVip = new Usuario("Maria", TipoUsuario.VIP);

        livroPadrao = new Livro("Clean Code", TipoLivro.PADRAO, new BigDecimal("100.00"));
        livroRaro = new Livro("GoF First Edition", TipoLivro.RARO, new BigDecimal("500.00"));
        livroBarato = new Livro("Livrinho", TipoLivro.PADRAO, new BigDecimal("15.00"));
    }

    @Test
    @DisplayName("Cenário: Devolução sem atraso (0 dias). Multa deve ser Zero.")
    void devolucaoNoPrazo() {
        Devolucao devolucao = new Devolucao(livroPadrao, usuarioPadrao, 0);

        assertEquals(0, BigDecimal.ZERO.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, BigDecimal.ZERO.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, BigDecimal.ZERO.compareTo(decorator.calcular(devolucao)));
    }

    @Test
    @DisplayName("Cenário: Livro padrão, Usuário padrão, 5 dias de atraso. Multa deve ser 10.00 (5 * 2).")
    void devolucaoPadrao5Dias() {
        Devolucao devolucao = new Devolucao(livroPadrao, usuarioPadrao, 5);
        BigDecimal esperado = new BigDecimal("10.00");

        assertEquals(0, esperado.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(decorator.calcular(devolucao)));
    }

    @Test
    @DisplayName("Cenário: Livro raro, Usuário padrão, 5 dias de atraso. Multa deve ser 20.00 (5 * 2 * 2).")
    void devolucaoLivroRaro() {
        Devolucao devolucao = new Devolucao(livroRaro, usuarioPadrao, 5);
        BigDecimal esperado = new BigDecimal("20.00");

        assertEquals(0, esperado.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(decorator.calcular(devolucao)));
    }

    @Test
    @DisplayName("Cenário: Livro padrão, Usuário VIP, 5 dias de atraso. Multa deve ser 5.00 (5 * 2 * 0.5).")
    void devolucaoUsuarioVip() {
        Devolucao devolucao = new Devolucao(livroPadrao, usuarioVip, 5);
        BigDecimal esperado = new BigDecimal("5.00");

        assertEquals(0, esperado.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(decorator.calcular(devolucao)));
    }

    @Test
    @DisplayName("Cenário: Livro raro, Usuário VIP, 5 dias de atraso. Multa deve ser 10.00 (5 * 2 * 2 * 0.5).")
    void devolucaoLivroRaroUsuarioVip() {
        Devolucao devolucao = new Devolucao(livroRaro, usuarioVip, 5);
        BigDecimal esperado = new BigDecimal("10.00");

        assertEquals(0, esperado.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(decorator.calcular(devolucao)));
    }

    @Test
    @DisplayName("Cenário: O limite de multa nunca deve ultrapassar o valor do livro.")
    void limiteValorDaMulta() {
        // 10 dias * 2.00 = 20.00. O livro custa 15.00, então deve limitar a 15.00.
        Devolucao devolucao = new Devolucao(livroBarato, usuarioPadrao, 10);
        BigDecimal esperado = new BigDecimal("15.00");

        assertEquals(0, esperado.compareTo(procedural.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(strategy.calcular(devolucao)));
        assertEquals(0, esperado.compareTo(decorator.calcular(devolucao)));
    }
}
