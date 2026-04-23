package notifications;

public class EncryptionDecorator extends NotificationDecorator {

    public EncryptionDecorator(Notification wrappee) {
        super(wrappee);
    }

    public void send(String message) {
        String encrypted = "ENC(" + message + ")";
        super.send(encrypted);
    }
}
