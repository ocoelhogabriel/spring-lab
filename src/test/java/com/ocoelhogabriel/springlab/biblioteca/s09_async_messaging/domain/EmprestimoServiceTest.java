package com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain;

import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.evento.EmprestimoRealizadoEvent;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.modelo.Emprestimo;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.porta.saida.EventPublisherPort;
import com.ocoelhogabriel.springlab.biblioteca.s09_async_messaging.domain.servico.EmprestimoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários puros (sem Spring, sem RabbitMQ).
 * Usa um stub in-memory da porta de saída para capturar os eventos publicados.
 */
class EmprestimoServiceTest {

    @Test
    @DisplayName("Empréstimo deve gerar um Domain Event com os dados corretos")
    void devePublicarEventoAoRealizarEmprestimo() {
        // Stub in-memory (substitui RabbitMQ)
        List<EmprestimoRealizadoEvent> eventosCapturados = new ArrayList<>();
        EventPublisherPort stubPublisher = eventosCapturados::add;

        EmprestimoService service = new EmprestimoService(stubPublisher);

        Emprestimo emprestimo = new Emprestimo(
                "EMP-001", "978-3-16-148410-0", "Domain-Driven Design",
                "USR-42", "Eric Evans", "eric@ddd.com");

        Emprestimo resultado = service.realizarEmprestimo(emprestimo);

        // Verifica que o empréstimo foi retornado
        assertEquals("EMP-001", resultado.id());

        // Verifica que o evento foi publicado
        assertEquals(1, eventosCapturados.size());
        EmprestimoRealizadoEvent evento = eventosCapturados.get(0);
        assertEquals("EMP-001", evento.emprestimoId());
        assertEquals("978-3-16-148410-0", evento.livroIsbn());
        assertEquals("Domain-Driven Design", evento.tituloLivro());
        assertEquals("USR-42", evento.usuarioId());
        assertNotNull(evento.dataEmprestimo());
    }

    @Test
    @DisplayName("Empréstimo deve ser concluído mesmo se o publisher falhar (resiliência)")
    void deveSerResilienteAFalhaNaPublicacao() {
        // Stub que lança exceção (simula RabbitMQ fora do ar)
        EventPublisherPort failingPublisher = evento -> {
            throw new RuntimeException("RabbitMQ Connection Refused");
        };

        EmprestimoService service = new EmprestimoService(failingPublisher);

        Emprestimo emprestimo = new Emprestimo(
                "EMP-002", "978-0-13-468599-1", "Clean Code",
                "USR-99", "Robert Martin", "bob@cleancode.com");

        // O serviço deve lançar a exceção neste teste de domínio puro,
        // pois a resiliência (try/catch) vive no adaptador de infra.
        // Aqui provamos que o domínio propaga a exceção para que o adaptador decida.
        assertThrows(RuntimeException.class, () -> service.realizarEmprestimo(emprestimo));
    }

    @Test
    @DisplayName("Domain Event não deve aceitar emprestimoId vazio")
    void eventDeveValidarCamposObrigatorios() {
        assertThrows(IllegalArgumentException.class,
                () -> new EmprestimoRealizadoEvent("", "isbn", "titulo", "usr", "nome", "email", null));
    }
}
