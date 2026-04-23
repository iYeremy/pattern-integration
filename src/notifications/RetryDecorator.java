package notifications;

public class RetryDecorator extends NotificationDecorator {
    public RetryDecorator(Notification n) { super(n); }
    public void send(String message) {
        System.out.print("[RETRY] ");
        super.send(message);
    }
}
