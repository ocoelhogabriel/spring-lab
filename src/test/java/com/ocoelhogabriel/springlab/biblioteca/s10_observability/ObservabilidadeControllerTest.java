package com.ocoelhogabriel.springlab.biblioteca.s10_observability;

import com.ocoelhogabriel.springlab.biblioteca.s10_observability.infra.rest.ObservabilidadeController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ObservabilidadeControllerTest {

    @Autowired
    private ObservabilidadeController controller;

    @Test
    @DisplayName("Endpoint /ping deve retornar status UP e registrar métrica")
    void pingDeveRetornarStatusUp() {
        ResponseEntity<Map<String, String>> response = controller.ping("USR-42");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("UP", response.getBody().get("status"));
        assertEquals("USR-42", response.getBody().get("usuarioId"));
    }

    @Test
    @DisplayName("Endpoint /metricas-info deve listar as métricas disponíveis")
    void metricasInfoDeveRetornarInformacoes() {
        ResponseEntity<Map<String, String>> response = controller.metricasInfo();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("observabilidade.ping.total", response.getBody().get("metrica_customizada"));
    }
}
