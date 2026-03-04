package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.saida.banco;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Autor;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.saida.LivroRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class LivroDatabaseAdapter implements LivroRepositoryPort {

    private final LivroJpaRepository repository;

    public LivroDatabaseAdapter(LivroJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Livro salvar(Livro livro) {
        String autoresString = livro.getAutores().stream()
                .map(Autor::nome)
                .collect(Collectors.joining(", "));

        LivroJpaEntity entity = new LivroJpaEntity(livro.getIsbn(), livro.getTitulo(), autoresString);
        repository.save(entity);
        return livro;
    }

    @Override
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return repository.findByIsbn(isbn).map(entity -> {
            var autoresList = Arrays.stream(entity.getAutores().split(", "))
                    .map(Autor::new)
                    .collect(Collectors.toList());
            return new Livro(entity.getIsbn(), entity.getTitulo(), autoresList);
        });
    }
}
