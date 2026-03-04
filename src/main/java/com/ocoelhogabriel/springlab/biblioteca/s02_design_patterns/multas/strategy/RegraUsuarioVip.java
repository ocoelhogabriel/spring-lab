package com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.strategy;

import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.Devolucao;
import com.ocoelhogabriel.springlab.biblioteca.s02_design_patterns.multas.modelo.TipoUsuario;

import java.math.BigDecimal;

public class RegraUsuarioVip implements RegraCalculoMulta {
    @Override
    public BigDecimal aplicar(Devolucao devolucao, BigDecimal multaAtual) {
        if (devolucao.usuario().tipo() == TipoUsuario.VIP) {
            return multaAtual.multiply(new BigDecimal("0.5"));
        }
        return multaAtual;
    }
}
