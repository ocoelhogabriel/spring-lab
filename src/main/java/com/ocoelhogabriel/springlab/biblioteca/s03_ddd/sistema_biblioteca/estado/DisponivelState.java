package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Exemplar;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo.Usuario;

public class DisponivelState implements EstadoExemplar {

    @Override
    public void emprestar(Exemplar exemplar, Usuario usuario) {
        exemplar.setUsuarioEmprestimo(usuario);
        exemplar.mudarEstado(new EmprestadoState());
    }

    @Override
    public void reservar(Exemplar exemplar, Usuario usuario) {
        exemplar.setUsuarioReserva(usuario);
        exemplar.mudarEstado(new ReservadoState());
    }

    @Override
    public void enviarParaManutencao(Exemplar exemplar) {
        exemplar.mudarEstado(new EmManutencaoState());
    }
}
