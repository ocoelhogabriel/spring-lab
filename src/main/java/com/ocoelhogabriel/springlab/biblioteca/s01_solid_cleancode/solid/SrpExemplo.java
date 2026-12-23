package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

/**
 * Single Responsibility Principle (SRP) — Uma classe deve ter apenas um motivo
 * para mudar.
 * <p>
 * CENÁRIO: Gestão de uma entidade Livro.
 * <p>
 * ANTI-PATTERN: Uma classe que mistura Regras de Negócio, Persistência e
 * Formatação.
 * Motivos para mudar (Viola SRP):
 * 1. Mudou a regra de validação? Altera a classe.
 * 2. Mudou do PostgreSQL para MongoDB? Altera a classe.
 * 3. A API agora devolve XML em vez de JSON? Altera a classe.
 * <p>
 * PADRÃO SRP: Cada classe tem exatamente UMA responsabilidade (e um único
 * motivo para mudar).
 */
public class SrpExemplo {

    // ==================== ANTI-PATTERN ====================
    public static class LivroGodClass {
        private String titulo;
        private String autor;

        public LivroGodClass(String titulo, String autor) {
            this.titulo = titulo;
            this.autor = autor;
        }

        // Responsabilidade 1: Regras do Domínio
        public boolean isValido() {
            return titulo != null && !titulo.isBlank();
        }

        // Responsabilidade 2: Persistência (Infraestrutura)
        public void salvarNoBanco() {
            System.out.println("INSERT INTO livros (titulo, autor) VALUES ('" + titulo + "', '" + autor + "')");
        }

        // Responsabilidade 3: Formatação / Apresentação
        public String exportarParaJson() {
            return "{ \"titulo\": \"" + titulo + "\", \"autor\": \"" + autor + "\" }";
        }
    }

    // ==================== PADRÃO SRP ====================

    // Responsabilidade Única: Representar a Entidade de Domínio e suas regras
    public static class Livro {
        private String titulo;
        private String autor;

        public Livro(String titulo, String autor) {
            this.titulo = titulo;
            this.autor = autor;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }

        public boolean isValido() {
            return titulo != null && !titulo.isBlank();
        }
    }

    // Responsabilidade Única: Tratar a persistência no banco de dados (Repository)
    public static class LivroRepository {
        public void salvar(Livro livro) {
            // Se o banco mudar de SQL para NoSQL, apenas esta classe é impactada.
            System.out.println("Salvando o livro " + livro.getTitulo() + " usando Spring Data JPA...");
        }
    }

    // Responsabilidade Única: Tratar a formatação ou comunicação com o mundo
    // externo
    public static class LivroFormatter {
        public String toJson(Livro livro) {
            // Se precisarmos formatar datas de um jeito diferente ou mudar para XML,
            // apenas esta classe muda. A entidade e o repositório continuam intactos.
            return "{ \"titulo\": \"" + livro.getTitulo() + "\", \"autor\": \"" + livro.getAutor() + "\" }";
        }
    }
}
