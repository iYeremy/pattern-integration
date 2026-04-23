package notifications;

public class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(Notification n) { super(n); }
    public void send(String message) {
        System.out.print("[LOG] ");
        super.send(message);
    }
}
