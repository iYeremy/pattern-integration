package app;

import observers.Client;
import observers.Logistic;
import shipments.ExpressShipping;
import shipments.StandardShipping;
import subjects.Order;

public class Main {
    public static void main(String[] args) {
        // Singleton 
        SystemConfig config = SystemConfig.getInstance();
        System.out.println("Current System Configuration:");
        System.out.println("Tax: " + config.getTax());
        System.out.println("Currency: " + config.getCurrency());
        System.out.println("Discount: " + config.getDiscount());
        System.out.println("---");

        // Factory 
        Order nationalOrder = OrderFactory.createOrder("national", "ORD001");
        Order internationalOrder = OrderFactory.createOrder("international", "ORD002");
        System.out.println("Order created (National): " + nationalOrder.getId() + " with status: " + nationalOrder.getStatus());
        System.out.println("Order created (International): " + internationalOrder.getId() + " with status: " + internationalOrder.getStatus());
        System.out.println("---");

        // Observer 
        Client client1 = new Client("John Doe");
        Logistic logistic = new Logistic();
        
        nationalOrder.addObserver(client1);
        nationalOrder.addObserver(logistic);
        System.out.println("Observers attached to nationalOrder.");
        System.out.println("---");

        // Strategy  & Observer
        System.out.println("National Order (ORD001) initial shipping cost (weight 10): " + nationalOrder.calculateShipping(10));
        nationalOrder.setStatus("in preparation"); 
        
        System.out.println("Changing nationalOrder shipping strategy to ExpressShipping.");
        nationalOrder.setShippingStrategy(new ExpressShipping());
        System.out.println("National Order (ORD001) new shipping cost (weight 10): " + nationalOrder.calculateShipping(10));
        nationalOrder.setStatus("shipped");
        System.out.println("---");

        System.out.println("International Order (ORD002) initial shipping cost (weight 20): " + internationalOrder.calculateShipping(20));
        internationalOrder.setStatus("processing customs");
        System.out.println("---");

        Client client2 = new Client("Jane Smith");
        internationalOrder.addObserver(client2);
        System.out.println("Client Jane Smith attached to internationalOrder.");
        internationalOrder.setStatus("delivered");
        System.out.println("International Order (ORD002) new shipping cost (weight 20): " + internationalOrder.calculateShipping(20));
        System.out.println("---");
        
        System.out.println("Demonstrating another order with decorators.");
        Order scheduledOrder = OrderFactory.createOrder("scheduled", "ORD003");
        Client client3 = new Client("Alice");
        Logistic logistic2 = new Logistic();
        
        scheduledOrder.addObserver(client3);
        scheduledOrder.addObserver(logistic2);
        
        scheduledOrder.setStatus("created");
        scheduledOrder.setStatus("in transit");
        scheduledOrder.setStatus("delivered");
    }
}

