package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.excecao.MudancaEstadoInvalidaException;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Exemplar;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Usuario;

/**
 * Interface que define as transições do State Pattern.
 * Utiliza métodos default do Java 8+ para evitar duplicação de erro de
 * transições inválidas,
 * respeitando o ISP e facilitando a implementação das subclasses concretas.
 */
public interface EstadoExemplar {
    default void emprestar(Exemplar exemplar, Usuario usuario) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'emprestar' não permitida no estado: " + this.getClass().getSimpleName());
    }

    default void devolver(Exemplar exemplar) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'devolver' não permitida no estado: " + this.getClass().getSimpleName());
    }

    default void reservar(Exemplar exemplar, Usuario usuario) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'reservar' não permitida no estado: " + this.getClass().getSimpleName());
    }

    default void cancelarReserva(Exemplar exemplar) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'cancelarReserva' não permitida no estado: " + this.getClass().getSimpleName());
    }

    default void enviarParaManutencao(Exemplar exemplar) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'enviarParaManutencao' não permitida no estado: " + this.getClass().getSimpleName());
    }

    default void reparar(Exemplar exemplar) {
        throw new MudancaEstadoInvalidaException(
                "Operação 'reparar' não permitida no estado: " + this.getClass().getSimpleName());
    }
}
