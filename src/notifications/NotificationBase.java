package notifications;

public class NotificationBase implements Notification {

    public void send(String message) {
        System.out.println("Sending notification: " + message);
    }
}
