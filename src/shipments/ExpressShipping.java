package shipments;
import app.SystemConfig;

public class ExpressShipping implements ShippingStrategy {
    public double calculateCost(double weight) {
        SystemConfig c = SystemConfig.getInstance();
        return (weight * 5.0 + 10) * (1 + c.getTax()) * (1 - c.getDiscount());
    }
}
