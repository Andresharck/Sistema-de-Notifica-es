import java.util.ArrayList;
import java.util.Scanner;

public class Classe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(new NotificacaoEmail());
        notificacoes.add(new SMS.NotificacaoSMS());
        notificacoes.add(new Whats.NotificacaoWhats());

        System.out.println("Escolha o tipo de notificação:");
        System.out.println("1 - E-mail");
        System.out.println("2 - SMS");
        System.out.println("3 - WhatsApp");

        int opcao = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite a mensagem: ");
        String mensagem = sc.nextLine();

        servenot servico = new servenot();

        switch (opcao) {
            case 1:
                servico.notificarCliente(notificacoes.get(0), mensagem);
                break;
            case 2:
                servico.notificarCliente(notificacoes.get(1), mensagem);
                break;
            case 3:
                servico.notificarCliente(notificacoes.get(2), mensagem);
                break;
            default:
                System.out.println("Opção inválida.");
        }

        sc.close();
    }
}

