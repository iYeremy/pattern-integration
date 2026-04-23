package subjects;
import observers.Observer;
import shipments.ShippingStrategy;
import java.util.*;

public abstract class Order implements Subject {
    protected String id;
    protected String status = "creado";
    protected ShippingStrategy strategy;
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }
    public void notifyObservers() {
        for (Observer o : observers) o.update(id, status);
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }

    public void setShippingStrategy(ShippingStrategy s) { this.strategy = s; }
    public double calculateShipping(double weight) { return strategy.calculateCost(weight); }
    public String getId() { return id; }
    public String getStatus() { return status; }
}
