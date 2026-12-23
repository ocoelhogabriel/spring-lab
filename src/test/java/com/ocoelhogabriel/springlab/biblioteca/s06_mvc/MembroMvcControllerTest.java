package com.ocoelhogabriel.springlab.biblioteca.s06_mvc;

import com.ocoelhogabriel.springlab.biblioteca.s06_mvc.MembroMvcController.MembroRequest;
import com.ocoelhogabriel.springlab.biblioteca.s06_mvc.MembroMvcController.MembroResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MembroMvcControllerTest {

    @Autowired
    private MembroMvcController controller;

    @Test
    @DisplayName("CRUD: Criar membro, listar, buscar por ID e remover")
    void deveFazerCrudCompleto() {
        // CREATE
        var request = new MembroRequest("João Silva", "joao@lib.com", "ESTUDANTE");
        ResponseEntity<MembroResponse> postResponse = controller.criar(request);

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        String membroId = postResponse.getBody().id();
        assertNotNull(membroId);
        assertEquals("João Silva", postResponse.getBody().nome());

        // READ (por ID)
        ResponseEntity<MembroResponse> getResponse = controller.buscarPorId(membroId);
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertEquals("joao@lib.com", getResponse.getBody().email());

        // LIST
        ResponseEntity<List<MembroResponse>> listResponse = controller.listar();
        assertEquals(HttpStatus.OK, listResponse.getStatusCode());
        assertFalse(listResponse.getBody().isEmpty());

        // DELETE
        ResponseEntity<Void> deleteResponse = controller.remover(membroId);
        assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());

        // Verificar que foi removido
        ResponseEntity<MembroResponse> getAfterDelete = controller.buscarPorId(membroId);
        assertEquals(HttpStatus.NOT_FOUND, getAfterDelete.getStatusCode());
    }

    @Test
    @DisplayName("MVC: Criar membro com nome vazio deve retornar 400 Bad Request")
    void deveRejeitarNomeVazio() {
        var request = new MembroRequest("", "email@test.com", "PROFESSOR");
        ResponseEntity<MembroResponse> response = controller.criar(request);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}
