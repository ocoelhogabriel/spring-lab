package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

import java.math.BigDecimal;

/**
 * Open/Closed Principle (OCP) — Aberto para extensão, fechado para modificação.
 * <p>
 * CENÁRIO: Cálculo de desconto por tipo de membro da biblioteca.
 * <p>
 * ANTI-PATTERN: Classe com switch/case que precisa ser modificada para cada
 * novo tipo.
 * PADRÃO OCP: Interface + polimorfismo. Novos tipos são adicionados sem tocar
 * no código existente.
 */
public class OcpExemplo {

    // ==================== ANTI-PATTERN ====================
    // Viola OCP: cada novo tipo de membro exige alteração nesta classe.
    public static class CalculadoraDescontoViolacao {
        public BigDecimal calcularDesconto(String tipoMembro, BigDecimal valor) {
            return switch (tipoMembro) {
                case "ESTUDANTE" -> valor.multiply(BigDecimal.valueOf(0.20));
                case "PROFESSOR" -> valor.multiply(BigDecimal.valueOf(0.30));
                case "IDOSO" -> valor.multiply(BigDecimal.valueOf(0.15));
                default -> BigDecimal.ZERO;
            };
        }
    }

    // ==================== PADRÃO OCP ====================
    // Interface aberta para extensão via novas implementações.
    public interface RegraDesconto {
        BigDecimal calcular(BigDecimal valor);

        boolean seAplica(String tipoMembro);
    }

    public static class DescontoEstudante implements RegraDesconto {
        public BigDecimal calcular(BigDecimal valor) {
            return valor.multiply(BigDecimal.valueOf(0.20));
        }

        public boolean seAplica(String tipoMembro) {
            return "ESTUDANTE".equals(tipoMembro);
        }
    }

    public static class DescontoProfessor implements RegraDesconto {
        public BigDecimal calcular(BigDecimal valor) {
            return valor.multiply(BigDecimal.valueOf(0.30));
        }

        public boolean seAplica(String tipoMembro) {
            return "PROFESSOR".equals(tipoMembro);
        }
    }

    public static class DescontoIdoso implements RegraDesconto {
        public BigDecimal calcular(BigDecimal valor) {
            return valor.multiply(BigDecimal.valueOf(0.15));
        }

        public boolean seAplica(String tipoMembro) {
            return "IDOSO".equals(tipoMembro);
        }
    }

    // Calculadora fechada para modificação: novas regras são adicionadas via
    // injeção de dependência.
    public static class CalculadoraDescontoOcp {
        private final java.util.List<RegraDesconto> regras;

        public CalculadoraDescontoOcp(java.util.List<RegraDesconto> regras) {
            this.regras = regras;
        }

        public BigDecimal calcularDesconto(String tipoMembro, BigDecimal valor) {
            return regras.stream()
                    .filter(r -> r.seAplica(tipoMembro))
                    .findFirst()
                    .map(r -> r.calcular(valor))
                    .orElse(BigDecimal.ZERO);
        }
    }
}
