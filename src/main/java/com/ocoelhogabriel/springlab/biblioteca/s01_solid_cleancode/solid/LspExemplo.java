package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

/**
 * Liskov Substitution Principle (LSP) — Classes derivadas devem poder
 * substituir suas classes base
 * sem quebrar o comportamento esperado pelo programa.
 * <p>
 * CENÁRIO: Cobrança de mensalidade de Assinaturas da Biblioteca.
 * <p>
 * ANTI-PATTERN: Uma subclasse que altera a precondição ou poscondição esperada
 * da classe Base,
 * por exemplo, lançando exceções não previstas ou recusando um comportamento
 * raiz.
 */
public class LspExemplo {

    // ==================== ANTI-PATTERN ====================
    public static class Conta {
        public void cobrar(double valor) {
            System.out.println("Cobrando R$" + valor);
        }
    }

    // Viola o LSP! Se alguém receber um tipo 'Conta' genérico e chamar cobrar(),
    // a aplicação vai explodir inesperadamente porque a classe derivada MUDOU o
    // contrato prometido.
    public static class ContaGratuitaRuim extends Conta {
        @Override
        public void cobrar(double valor) {
            throw new UnsupportedOperationException("Contas gratuitas não podem ser cobradas!");
        }
    }

    // Serviço que sofre com a violação (precisa ficar checando tipos com
    // instanceof, o que viola o OCP também).
    public static class ProcessadorCobrançaRuim {
        public void processarMensalidade(Conta c) {
            // O código cliente não deveria saber qual é o subtipo. Ele confia na abstração
            // 'Conta'.
            c.cobrar(29.90); // Se for ContaGratuitaRuim, isso explode em runtime.
        }
    }

    // ==================== PADRÃO LSP ====================
    // A abstração correta não força classes a herdar comportamentos que não
    // possuem.
    public interface ContaBase {
        String obterDadosAssinante();
    }

    public interface ContaCobravel extends ContaBase {
        void cobrar(double valor);
    }

    public static class ContaPremium implements ContaCobravel {
        public String obterDadosAssinante() {
            return "João VIP";
        }

        public void cobrar(double valor) {
            System.out.println("Cobrando R$" + valor + " do cartão associado.");
        }
    }

    public static class ContaGratuita implements ContaBase {
        public String obterDadosAssinante() {
            return "Maria Grátis";
        }
        // Não implementa ContaCobravel, logo não pode ser passada ao
        // ProcessadorCobrança!
    }

    // O serviço aceita apenas o que GARANTE o contrato cobrar().
    public static class ProcessadorCobrançaBom {
        public void processarMensalidade(ContaCobravel c) {
            c.cobrar(29.90); // Isso nunca vai quebrar, a substituição é sempre segura.
        }
    }
}
