package com.ocoelhogabriel.springlab.biblioteca.ddd.sistema_biblioteca.estado;

import com.ocoelhogabriel.springlab.biblioteca.ddd.sistema_biblioteca.modelo.Exemplar;

public class EmManutencaoState implements EstadoExemplar {

    @Override
    public void reparar(Exemplar exemplar) {
        exemplar.mudarEstado(new DisponivelState());
    }
}
