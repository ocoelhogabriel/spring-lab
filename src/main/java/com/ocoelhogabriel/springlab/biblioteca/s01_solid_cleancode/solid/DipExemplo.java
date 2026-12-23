package com.ocoelhogabriel.springlab.biblioteca.s01_solid_cleancode.solid;

import java.util.Map;

import java.util.Map;

/**
 * Dependency Inversion Principle (DIP) — Dependa de abstrações, não de
 * implementações concretas.
 * <p>
 * CENÁRIO: Sistema de notificação de atraso de devolução de livros.
 * <p>
 * ANTI-PATTERN: O serviço depende diretamente de classes concretas
 * (ServicoEmailSmtp).
 * PADRÃO DIP: O serviço depende de uma interface (CanalNotificacao) injetada
 * via construtor.
 */
public class DipExemplo {

    // ==================== ANTI-PATTERN ====================
    public static class ServicoEmailSmtp {
        public void enviar(String dest, String msg) {
            System.out.println("SMTP: " + msg);
        }
    }

    public static class NotificadorAtrasoViolacao {
        private final ServicoEmailSmtp email = new ServicoEmailSmtp(); // Acoplamento forte

        public void notificar(String usuario, String livro) {
            email.enviar(usuario, "O livro '" + livro + "' está em atraso!");
        }
    }

    // ==================== PADRÃO DIP ====================
    public interface CanalNotificacao {
        void enviar(String destinatario, String mensagem);
    }

    public enum TipoCanal {
        EMAIL, SMS, PUSH
    }

    public static class EmailNotificador implements CanalNotificacao {
        public void enviar(String destinatario, String mensagem) {
            System.out.println("[EMAIL] Para " + destinatario + ": " + mensagem);
        }
    }

    public static class SmsNotificador implements CanalNotificacao {
        public void enviar(String destinatario, String mensagem) {
            System.out.println("[SMS] Para " + destinatario + ": " + mensagem);
        }
    }

    public static class PushNotificador implements CanalNotificacao {
        public void enviar(String destinatario, String mensagem) {
            System.out.println("[PUSH] Para " + destinatario + ": " + mensagem);
        }
    }

    // DIP com canal fixo — bom quando o canal é decidido na configuração/setup.
    public static class NotificadorAtrasoDip {
        private final CanalNotificacao canal;

        public NotificadorAtrasoDip(CanalNotificacao canal) {
            this.canal = canal;
        }

        public String notificar(String usuario, String livro) {
            String msg = "O livro '" + livro + "' está em atraso!";
            canal.enviar(usuario, msg);
            return msg;
        }
    }

    // ==================== DIP COM SELEÇÃO DINÂMICA ====================
    // Permite ESCOLHER qual canal usar em cada notificação,
    // sem acoplar a nenhuma implementação concreta.
    // O Map é injetado com todas as implementações disponíveis.
    public static class NotificadorMultiCanal {
        private final Map<TipoCanal, CanalNotificacao> canais;

        public NotificadorMultiCanal(Map<TipoCanal, CanalNotificacao> canais) {
            this.canais = canais;
        }

        /**
         * Envia a notificação pelo canal escolhido pelo chamador.
         * O serviço continua dependendo da abstração (CanalNotificacao),
         * mas agora o CHAMADOR decide qual canal usar por invocação.
         */
        public String notificar(String usuario, String livro, TipoCanal tipoCanal) {
            CanalNotificacao canal = canais.get(tipoCanal);
            if (canal == null) {
                throw new IllegalArgumentException("Canal não registrado: " + tipoCanal);
            }
            String msg = "O livro '" + livro + "' está em atraso!";
            canal.enviar(usuario, msg);
            return msg;
        }
    }
}
