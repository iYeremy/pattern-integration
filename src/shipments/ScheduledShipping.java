package shipments;

public class ScheduledShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return weight * 2.0 + 5.0; 
    }
}
