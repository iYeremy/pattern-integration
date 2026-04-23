package notifications;

public class EncryptionDecorator extends NotificationDecorator {
    public EncryptionDecorator(Notification n) { super(n); }
    public void send(String message) {
        super.send("ENC{" + message + "}");
    }
}
