public class Main {
    public static void main(String[] args) {
        Message msg = new TextMessage("Якесь повідомлення для тесту, всеодно зашифрує");
        System.out.println("Оригінальне повідомлення:");
        System.out.println(msg.getText());

        msg = new EncryptedMessage(msg);
        System.out.println("\nПісля шифрування:");
        System.out.println(msg.getText());


        msg = new TimestampedMessage(msg);
        System.out.println("\nПісля додавання дати та часу:");
        System.out.println(msg.getText());

        msg = new AuthorMessage(msg, "Istratii Andrii");
        System.out.println("\nПісля додавання ПІБ автора:");
        System.out.println(msg.getText());

        msg = new CompressedMessage(msg);
        System.out.println("\nПісля стиснення:");
        System.out.println(msg.getText());
    }
}
