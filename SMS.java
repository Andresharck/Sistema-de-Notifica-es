public class SMS {
    public static class NotificacaoSMS implements notificacao {
        @Override
        public void enviarMensagem(String mensagem) {
            System.out.println("Enviando notificação por SMS: " + mensagem);
        }
    }
}


