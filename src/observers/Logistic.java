package observers;
import notifications.*;

public class Logistic implements Observer {
    private Notification n = new RetryDecorator(new NotificationBase());
    public void update(String id, String status) {
        n.send("Logística: Pedido " + id + " -> " + status);
    }
}
