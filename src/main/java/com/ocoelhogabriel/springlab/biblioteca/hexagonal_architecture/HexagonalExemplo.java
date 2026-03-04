package com.ocoelhogabriel.springlab.biblioteca.hexagonal_architecture;

public class HexagonalExemplo {
    
    // Core Domain
    record Livro(String titulo) {}

    // Port In (Use Case)
    interface RegistrarLivroUseCase {
        void registrar(Livro livro);
    }

    // Port Out (Repository)
    interface LivroRepositoryPort {
        void salvar(Livro livro);
    }

    // Application Service (Domain)
    class LivroService implements RegistrarLivroUseCase {
        private final LivroRepositoryPort repository;
        
        public LivroService(LivroRepositoryPort repository) {
            this.repository = repository;
        }

        @Override
        public void registrar(Livro livro) {
            // Regras puras
            repository.salvar(livro);
        }
    }

    // Adapter Out
    class PostgresLivroAdapter implements LivroRepositoryPort {
        @Override
        public void salvar(Livro livro) {
            System.out.println("Salvando no DB: " + livro.titulo());
        }
    }
}
