package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

/**
 * Interface Segregation Principle (ISP) — Clientes não devem ser forçados a
 * depender de interfaces que não usam.
 * <p>
 * CENÁRIO: Ações possíveis em arquivos/documentos da biblioteca (Livro físico,
 * E-Book, Audiolivro).
 * <p>
 * ANTI-PATTERN: Uma "Interface Gorda" (Fat Interface) com métodos que nem todos
 * os itens suportam.
 * PADRÃO ISP: Interfaces menores e mais focadas.
 */
public class IspExemplo {

    // ==================== ANTI-PATTERN ====================
    // Interface "Gorda": Mistura conceito de papel (imprimir) e digital (fazer
    // download/ouvir).
    public interface ItemBiblioteca {
        void emprestar();

        void devolver();

        void imprimir(); // Só faz sentido para Livro Físico

        void fazerDownload(); // Só faz sentido para E-Book

        void ouvirAudio(); // Só faz sentido para Audiolivro
    }

    // Viola ISP: O EBook é obrigado a implementar métodos 'imprimir' e 'ouvirAudio'
    // que não fazem sentido.
    public static class EBookRuim implements ItemBiblioteca {
        public void emprestar() {
            System.out.println("E-Book emprestado.");
        }

        public void devolver() {
            System.out.println("E-Book devolvido.");
        }

        public void imprimir() {
            throw new UnsupportedOperationException("E-Books não podem ser impressos fisicamente.");
        }

        public void fazerDownload() {
            System.out.println("Baixando PDF...");
        }

        public void ouvirAudio() {
            throw new UnsupportedOperationException("E-Books em PDF não têm narração em áudio.");
        }
    }

    // ==================== PADRÃO ISP ====================

    // Interfaces segregadas (pequenas e focadas).
    public interface Locavel {
        void emprestar();

        void devolver();
    }

    public interface Imprimivel {
        void imprimir();
    }

    public interface Baixavel {
        void fazerDownload();
    }

    public interface Audivel {
        void ouvirAudio();
    }

    // A classe só implementa o que realmente faz sentido e suporta. Não somos
    // forçados a lançar exceções.
    public static class EBookBom implements Locavel, Baixavel {
        public void emprestar() {
            System.out.println("E-Book emprestado.");
        }

        public void devolver() {
            System.out.println("E-Book devolvido.");
        }

        public void fazerDownload() {
            System.out.println("Baixando PDF...");
        }
    }

    public static class LivroFisicoBom implements Locavel, Imprimivel {
        public void emprestar() {
            System.out.println("Livro físico emprestado.");
        }

        public void devolver() {
            System.out.println("Livro físico devolvido à estante.");
        }

        public void imprimir() {
            System.out.println("Imprimindo páginas na gráfica...");
        }
    }
}
