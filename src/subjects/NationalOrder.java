package subjects;
import shipments.StandardShipping;

public class NationalOrder extends Order {
    public NationalOrder(String id) {
        this.id = id;
        this.strategy = new StandardShipping();
    }
}
