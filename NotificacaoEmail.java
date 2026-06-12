public class NotificacaoEmail implements notificacao {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando notificação por email: " + mensagem);
    }
}


