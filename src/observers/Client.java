package observers;
import notifications.*;

public class Client implements Observer {
    private Notification n = new LoggingDecorator(new EncryptionDecorator(new NotificationBase()));
    public void update(String id, String status) {
        n.send("Cliente: Pedido " + id + " -> " + status);
    }
}
