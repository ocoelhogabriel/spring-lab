package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.excecao.MudancaEstadoInvalidaException;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Exemplar;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Usuario;

public class ReservadoState implements EstadoExemplar {

    @Override
    public void emprestar(Exemplar exemplar, Usuario usuario) {
        if (!exemplar.getUsuarioReserva().id().equals(usuario.id())) {
            throw new MudancaEstadoInvalidaException(
                    "Apenas o usuário que reservou o exemplar pode efetivar o empréstimo.");
        }

        exemplar.setUsuarioReserva(null);
        exemplar.setUsuarioEmprestimo(usuario);
        exemplar.mudarEstado(new EmprestadoState());
    }

    @Override
    public void cancelarReserva(Exemplar exemplar) {
        exemplar.setUsuarioReserva(null);
        exemplar.mudarEstado(new DisponivelState());
    }
}
