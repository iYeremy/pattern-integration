package subjects;

import shipments.ShippingStrategy;

import java.util.ArrayList;
import java.util.List;

import observers.Observer;

public class Order implements Subject {

    private String id;
    private String status;

    private ShippingStrategy strategy;
    private List<Observer> observers = new ArrayList<>();

    public Order(String id, ShippingStrategy strategy) {
        this.id = id;
        this.strategy = strategy;
        this.status = "created";
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(id, status);
        }
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }

    public String getStatus() {
        return status;
    }

    public double calculateShipping(double weight) {
        return strategy.calculateCost(weight);
    }

    public void setShippingStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public String getId() {
        return id;
    }
}
