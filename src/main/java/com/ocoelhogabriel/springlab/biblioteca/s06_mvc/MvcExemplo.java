package com.ocoelhogabriel.springlab.biblioteca.s06_mvc;

public class MvcExemplo {
    // Model (Camada de Dados / Entidade)
    record UsuarioModel(String id, String nome) {}

    // Service (Regra de Negócio)
    class UsuarioService {
        public UsuarioModel buscarUsuario() {
            return new UsuarioModel("1", "Clean Coder");
        }
    }

    // Controller (Porta de Entrada Web)
    class UsuarioController {
        private final UsuarioService service;

        public UsuarioController(UsuarioService service) {
            this.service = service;
        }

        public String obterDashboard() {
            var usuario = service.buscarUsuario();
            return "Visualizando dashboard do " + usuario.nome(); 
        }
    }
}
