package observers;

import notifications.EncryptionDecorator;
import notifications.LoggingDecorator;
import notifications.Notification;
import notifications.NotificationBase;

public class Client implements Observer {

    private String name;
    private Notification clientNotification;

    public Client(String name) {
        this.name = name;
        Notification baseNotification = new NotificationBase();
        Notification encryptedNotification = new EncryptionDecorator(baseNotification);
        this.clientNotification = new LoggingDecorator(encryptedNotification);
    }

    public void update(String orderId, String status) {
        String message = "Client " + name + " notified. Order " + orderId + " is now: " + status;
        clientNotification.send(message);
    }
}
