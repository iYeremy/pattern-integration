package app;

import shipments.*;
import subjects.Order;

public class OrderFactory {

    public static Order createOrder(String type, String id) {

        if (type.equalsIgnoreCase("national")) {
            return new Order(id, new StandardShipping());

        } else if (type.equalsIgnoreCase("international")) {
            return new Order(id, new ExpressShipping());

        } else if (type.equalsIgnoreCase("scheduled")) {
            return new Order(id, new ScheduledShipping());
        }

        throw new IllegalArgumentException("Unknown order type");
    }
}
