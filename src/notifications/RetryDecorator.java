package notifications;

public class RetryDecorator extends NotificationDecorator {

    private int retries;

    public RetryDecorator(Notification wrappee, int retries) {
        super(wrappee);
        this.retries = retries;
    }

    @Override
    public void send(String message) {
        int attempts = 0;
        while (attempts <= retries) {
            try {
                System.out.println("[RETRY] Attempt " + (attempts + 1) + "/" + (retries + 1));
                super.send(message);
                return;
            } catch (Exception e) {
                attempts++;
                if (attempts > retries) {
                    System.out.println("[RETRY] Failed after " + (retries + 1) + " attempts.");
                    throw e;
                }
            }
        }
    }
}
