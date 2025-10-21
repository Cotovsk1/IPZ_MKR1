public class EncryptedMessage extends MessageDecorator{
    public EncryptedMessage(Message message){
        super(message);
    }

    @Override
    public String getText() {
     String text = message.getText();
     StringBuilder encryptedText = new StringBuilder();

     for (char c : text.toCharArray()){
         encryptedText.append((char)(c + 1));
     }
     return encryptedText.toString();
    }
}
