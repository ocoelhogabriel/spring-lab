package com.ocoelhogabriel.springlab.biblioteca.ddd.sistema_biblioteca.excecao;

public class MudancaEstadoInvalidaException extends RuntimeException {
    public MudancaEstadoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
