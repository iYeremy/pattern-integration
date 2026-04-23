package shipments;
import app.SystemConfig;

public class StandardShipping implements ShippingStrategy {
    public double calculateCost(double weight) {
        SystemConfig c = SystemConfig.getInstance();
        return (weight * 2.0) * (1 + c.getTax()) * (1 - c.getDiscount());
    }
}
