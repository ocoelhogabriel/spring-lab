package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

public class SrpExemplo {
    // Ruim: Múltiplas responsabilidades (Gerar Relatório e Enviar Email)
    class RelatorioComEmail {
        public void gerarEEnviar() {
            String dados = "Dados do relatorio";
            System.out.println("Enviando " + dados + " por email");
        }
    }

    // Bom: Separação de Responsabilidade (SRP)
    class GeradorRelatorio {
        public String gerar() {
            return "Dados do relatorio puro";
        }
    }

    class ServicoEmail {
        public void enviar(String dados) {
            System.out.println("Enviando " + dados + " por email");
        }
    }
}
