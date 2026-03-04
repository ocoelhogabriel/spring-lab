package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado.*;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.excecao.MudancaEstadoInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExemplarStateTest {

    private Exemplar exemplar;
    private Usuario joao;
    private Usuario maria;

    @BeforeEach
    void setUp() {
        exemplar = new Exemplar("123", "LIVRO-ABC");
        joao = new Usuario("u1", "João");
        maria = new Usuario("u2", "Maria");
    }

    @Test
    @DisplayName("Um Exemplar novo deve iniciar no estado Disponível")
    void deveIniciarNoEstadoDisponivel() {
        assertInstanceOf(DisponivelState.class, exemplar.getEstadoAtual());
    }

    @Test
    @DisplayName("Quando disponível, deve permitir empréstimo e mudar para Emprestado")
    void deveEmprestarEModificarParaEmprestado() {
        exemplar.emprestar(joao);

        assertInstanceOf(EmprestadoState.class, exemplar.getEstadoAtual());
        assertEquals(joao, exemplar.getUsuarioEmprestimo());
        assertNull(exemplar.getUsuarioReserva());
    }

    @Test
    @DisplayName("Quando emprestado, deve rejeitar um novo empréstimo")
    void naoDevePermitirEmprestarQuandoJaEmprestado() {
        exemplar.emprestar(joao);

        MudancaEstadoInvalidaException exception = assertThrows(MudancaEstadoInvalidaException.class, () -> {
            exemplar.emprestar(maria);
        });

        assertTrue(exception.getMessage().contains("não permitida no estado: EmprestadoState"));
    }

    @Test
    @DisplayName("Quando emprestado, ao devolver deve voltar para Disponível")
    void deveDevolverExemplarMudandoParaDisponivel() {
        exemplar.emprestar(joao);
        exemplar.devolver();

        assertInstanceOf(DisponivelState.class, exemplar.getEstadoAtual());
        assertNull(exemplar.getUsuarioEmprestimo());
    }

    @Test
    @DisplayName("Quando disponível, deve permitir reserva e mudar para Reservado")
    void deveReservarExemplarMudandoParaReservado() {
        exemplar.reservar(joao);

        assertInstanceOf(ReservadoState.class, exemplar.getEstadoAtual());
        assertEquals(joao, exemplar.getUsuarioReserva());
    }

    @Test
    @DisplayName("Quando reservado, apenas o usuário da reserva pode efetivar o empréstimo")
    void devePermitirEmprestimoApenasParaOUsuarioQueReservou() {
        exemplar.reservar(joao);

        // Maria tenta efetivar o empréstimo do livro reservado por João
        MudancaEstadoInvalidaException exception = assertThrows(MudancaEstadoInvalidaException.class, () -> {
            exemplar.emprestar(maria);
        });

        assertEquals("Apenas o usuário que reservou o exemplar pode efetivar o empréstimo.", exception.getMessage());
        assertInstanceOf(ReservadoState.class, exemplar.getEstadoAtual());
    }

    @Test
    @DisplayName("Quando reservado, o usuário da reserva consegue efetivar o empréstimo")
    void deveEfetivarEmprestimoAposReserva() {
        exemplar.reservar(joao);
        exemplar.emprestar(joao);

        assertInstanceOf(EmprestadoState.class, exemplar.getEstadoAtual());
        assertEquals(joao, exemplar.getUsuarioEmprestimo());
        assertNull(exemplar.getUsuarioReserva());
    }

    @Test
    @DisplayName("Quando reservado, pode ser cancelado e voltar para Disponível")
    void deveCancelarReservaVoltandoParaDisponivel() {
        exemplar.reservar(joao);
        exemplar.cancelarReserva();

        assertInstanceOf(DisponivelState.class, exemplar.getEstadoAtual());
        assertNull(exemplar.getUsuarioReserva());
    }

    @Test
    @DisplayName("Quando disponível, ao enviar para manutenção vai para EmManutencao e não permite nada até reparar")
    void deveEnviarParaManutencaoVoltandoReparadoParaDisponivel() {
        exemplar.enviarParaManutencao();

        assertInstanceOf(EmManutencaoState.class, exemplar.getEstadoAtual());

        MudancaEstadoInvalidaException exception = assertThrows(MudancaEstadoInvalidaException.class, () -> {
            exemplar.emprestar(joao);
        });

        assertTrue(exception.getMessage().contains("não permitida no estado: EmManutencaoState"));

        exemplar.reparar();

        assertInstanceOf(DisponivelState.class, exemplar.getEstadoAtual());
    }
}
