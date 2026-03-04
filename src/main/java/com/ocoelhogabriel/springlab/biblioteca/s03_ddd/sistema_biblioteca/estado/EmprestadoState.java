package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Exemplar;

public class EmprestadoState implements EstadoExemplar {

    @Override
    public void devolver(Exemplar exemplar) {
        exemplar.setUsuarioEmprestimo(null);
        // Regra de negócio: Após devolução, se existir uma reserva ativa,
        // transitar para estado Reservado, senão ir para Disponível.
        if (exemplar.getUsuarioReserva() != null) {
            exemplar.mudarEstado(new ReservadoState());
        } else {
            exemplar.mudarEstado(new DisponivelState());
        }
    }
}
