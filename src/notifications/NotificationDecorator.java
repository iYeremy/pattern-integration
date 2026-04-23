package notifications;

public abstract class NotificationDecorator implements Notification {
    protected Notification wrappee;
    public NotificationDecorator(Notification n) { this.wrappee = n; }
    public void send(String message) { wrappee.send(message); }
}
