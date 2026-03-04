package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.saida.banco;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LivroJpaRepository extends JpaRepository<LivroJpaEntity, Long> {
    Optional<LivroJpaEntity> findByIsbn(String isbn);
}
