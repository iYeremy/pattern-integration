package app;
import subjects.*;

public class OrderFactory {
    public static Order createOrder(String type, String id) {
        if (type.equalsIgnoreCase("national")) return new NationalOrder(id);
        if (type.equalsIgnoreCase("international")) return new InternationalOrder(id);
        throw new IllegalArgumentException();
    }
}
