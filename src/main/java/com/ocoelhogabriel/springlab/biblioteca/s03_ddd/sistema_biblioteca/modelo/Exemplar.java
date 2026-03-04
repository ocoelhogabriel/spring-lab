package com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.modelo;

import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado.DisponivelState;
import com.ocoelhogabriel.springlab.biblioteca.s03_ddd.sistema_biblioteca.estado.EstadoExemplar;

/**
 * Entidade central Exemplar (Context no State Pattern).
 * Mantém e delega as transições de estado para a interface EstadoExemplar.
 */
public class Exemplar {
    private final String id;
    private final String livroId;
    private EstadoExemplar estadoAtual;
    private Usuario usuarioReserva;
    private Usuario usuarioEmprestimo;

    public Exemplar(String id, String livroId) {
        this.id = id;
        this.livroId = livroId;
        this.estadoAtual = new DisponivelState();
    }

    public void emprestar(Usuario usuario) {
        this.estadoAtual.emprestar(this, usuario);
    }

    public void devolver() {
        this.estadoAtual.devolver(this);
    }

    public void reservar(Usuario usuario) {
        this.estadoAtual.reservar(this, usuario);
    }

    public void cancelarReserva() {
        this.estadoAtual.cancelarReserva(this);
    }

    public void enviarParaManutencao() {
        this.estadoAtual.enviarParaManutencao(this);
    }

    public void reparar() {
        this.estadoAtual.reparar(this);
    }

    public void mudarEstado(EstadoExemplar novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public String getId() {
        return id;
    }

    public String getLivroId() {
        return livroId;
    }

    public Usuario getUsuarioReserva() {
        return usuarioReserva;
    }

    public void setUsuarioReserva(Usuario usuarioReserva) {
        this.usuarioReserva = usuarioReserva;
    }

    public Usuario getUsuarioEmprestimo() {
        return usuarioEmprestimo;
    }

    public void setUsuarioEmprestimo(Usuario usuarioEmprestimo) {
        this.usuarioEmprestimo = usuarioEmprestimo;
    }

    public EstadoExemplar getEstadoAtual() {
        return estadoAtual;
    }
}
