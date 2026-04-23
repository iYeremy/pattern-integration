package shipments;
import app.SystemConfig;

public class ScheduledShipping implements ShippingStrategy {
    public double calculateCost(double weight) {
        SystemConfig c = SystemConfig.getInstance();
        return (weight * 3.5 + 5) * (1 + c.getTax()) * (1 - c.getDiscount());
    }
}
