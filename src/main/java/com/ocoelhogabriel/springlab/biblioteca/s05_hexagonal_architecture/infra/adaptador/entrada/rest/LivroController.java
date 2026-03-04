package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.entrada.rest;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Autor;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.modelo.Livro;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.entrada.GestaoLivroUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/s05/livros")
public class LivroController {

    private final GestaoLivroUseCase useCase;

    // UseCase é Injetado pela porta de entrada (interface pura de domínio).
    // O Spring Boot sabe instanciá-lo porque configuramos em LivroConfig.
    public LivroController(GestaoLivroUseCase useCase) {
        this.useCase = useCase;
    }

    public record CriarLivroRequest(String isbn, String titulo, List<String> autores) {
    }

    public record LivroResponse(String isbn, String titulo, List<String> autores) {
    }

    @PostMapping
    public ResponseEntity<LivroResponse> registrar(@RequestBody CriarLivroRequest request) {
        var autoresDomainList = request.autores().stream()
                .map(Autor::new)
                .collect(Collectors.toList());

        Livro livroSalvo = useCase.registrarNovoLivro(new Livro(request.isbn(), request.titulo(), autoresDomainList));
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(livroSalvo));
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<LivroResponse> consultar(@PathVariable String isbn) {
        Livro livro = useCase.consultarPorIsbn(isbn);
        return ResponseEntity.ok(toResponse(livro));
    }

    private LivroResponse toResponse(Livro livro) {
        return new LivroResponse(
                livro.getIsbn(),
                livro.getTitulo(),
                livro.getAutores().stream().map(Autor::nome).collect(Collectors.toList()));
    }
}
