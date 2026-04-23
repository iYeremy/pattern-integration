package app;
import subjects.Order;
import observers.*;
import shipments.*;

public class Main {
    public static void main(String[] args) {
        Order p1 = OrderFactory.createOrder("national", "N-001");
        p1.addObserver(new Client());
        p1.addObserver(new Logistic());

        System.out.println("Costo inicial: " + p1.calculateShipping(10));
        p1.setStatus("en preparación");

        p1.setShippingStrategy(new ExpressShipping());
        System.out.println("Costo express: " + p1.calculateShipping(10));
        p1.setStatus("enviado");
    }
}
