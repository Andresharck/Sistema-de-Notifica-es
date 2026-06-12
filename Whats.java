public class Whats {
    public static class NotificacaoWhats implements notificacao {
        @Override
        public void enviarMensagem(String mensagem) {
            System.out.println("Enviando notificação pelo WhatsApp: " + mensagem);
        }
    }
}


