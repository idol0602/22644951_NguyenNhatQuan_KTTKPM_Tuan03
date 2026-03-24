package Observer.stock;

import Observer.observer.Observer;
import Observer.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Stock implements Subject<Double> {
    private final String symbol;
    private double price;
    private final List<Observer<Double>> observers = new ArrayList<>();

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double newPrice) {
        if (this.price == newPrice) return;
        this.price = newPrice;
        notifyObservers(newPrice);
    }

    @Override
    public void registerObserver(Observer<Double> o) {
        if (o != null && !observers.contains(o)) observers.add(o);
    }

    @Override
    public void removeObserver(Observer<Double> o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Double event) {
        for (Observer<Double> o : new ArrayList<>(observers)) {
            o.update(event);
        }
    }
}

