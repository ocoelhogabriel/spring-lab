package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.entrada.rest.LivroController;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.entrada.rest.LivroController.CriarLivroRequest;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.adaptador.entrada.rest.LivroController.LivroResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class LivroIntegrationTest {

    @Autowired
    private LivroController livroController;

    @Test
    @DisplayName("Teste de Ponto a Ponto: Criar e consultar livro no Spring Context completo")
    void deveCriarEConsultarLivro() {
        var request = new CriarLivroRequest("999-888", "Clean Architecture", List.of("Uncle Bob"));

        // Simula a request POST diretamente batendo no controller injetado com
        // dependências reais
        ResponseEntity<LivroResponse> postResponse = livroController.registrar(request);

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        assertEquals("999-888", postResponse.getBody().isbn());
        assertEquals("Clean Architecture", postResponse.getBody().titulo());

        // Simula a request GET
        ResponseEntity<LivroResponse> getResponse = livroController.consultar("999-888");

        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());
        assertEquals("999-888", getResponse.getBody().isbn());
        assertEquals("Uncle Bob", getResponse.getBody().autores().get(0));
    }
}
