package Sistema_de_notificação;

public class Main {
    public static void main(String[] args) {
        Notificacao email = new Email(
                "ana@exemplo.com",
                "Confira as novidades da nossa loja.",
                "Novidades para você!");

        Notificacao sms = new Sms(
                "(21) 91234-5678",
                "Seu pedido saiu para entrega.");

        Notificacao push = new Push(
                "ana_app",
                "Você recebeu uma nova oferta.",
                "Oferta especial!");

        email.enviar();
        sms.enviar();
        push.enviar();
    }
}
