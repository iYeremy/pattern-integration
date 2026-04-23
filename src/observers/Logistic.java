package observers;

import notifications.LoggingDecorator;
import notifications.Notification;
import notifications.NotificationBase;
import notifications.RetryDecorator;

public class Logistic implements Observer {

    private Notification logisticNotification;

    public Logistic() {
        Notification baseNotification = new NotificationBase();
        Notification loggedNotification = new LoggingDecorator(baseNotification);
        this.logisticNotification = new RetryDecorator(loggedNotification, 2); // Retry 2 times
    }

    public void update(String orderId, String status) {
        String message = "Logistics notified. Order " + orderId + " changed to: " + status;
        logisticNotification.send(message);
    }
}
