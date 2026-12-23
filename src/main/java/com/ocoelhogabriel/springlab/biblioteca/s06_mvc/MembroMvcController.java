package com.ocoelhogabriel.springlab.biblioteca.s06_mvc;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Demonstração completa do padrão MVC com Spring Boot.
 * <p>
 * Implementa um CRUD de Membros da Biblioteca com as 3 camadas:
 * - Model: Records imutáveis (MembroModel)
 * - Service: Regras de negócio (MembroService) — armazena em memória
 * - Controller: Porta de entrada REST (MembroController) —
 * HTTP→Service→Response
 */
@RestController
@RequestMapping("/api/s06/membros")
public class MembroMvcController {

    // ==================== MODEL ====================
    public record MembroRequest(String nome, String email, String tipoMembro) {
    }

    public record MembroResponse(String id, String nome, String email, String tipoMembro) {
    }

    // ==================== SERVICE (in-memory) ====================
    private final Map<String, MembroResponse> store = new ConcurrentHashMap<>();

    // ==================== CONTROLLER ====================
    @PostMapping
    public ResponseEntity<MembroResponse> criar(@RequestBody MembroRequest request) {
        if (request.nome() == null || request.nome().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        String id = UUID.randomUUID().toString().substring(0, 8);
        var membro = new MembroResponse(id, request.nome(), request.email(), request.tipoMembro());
        store.put(id, membro);
        return ResponseEntity.status(HttpStatus.CREATED).body(membro);
    }

    @GetMapping
    public ResponseEntity<List<MembroResponse>> listar() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembroResponse> buscarPorId(@PathVariable String id) {
        var membro = store.get(id);
        if (membro == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(membro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable String id) {
        if (store.remove(id) == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
