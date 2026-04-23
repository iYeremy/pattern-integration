package subjects;
import shipments.ExpressShipping;

public class InternationalOrder extends Order {
    public InternationalOrder(String id) {
        this.id = id;
        this.strategy = new ExpressShipping();
    }
}
