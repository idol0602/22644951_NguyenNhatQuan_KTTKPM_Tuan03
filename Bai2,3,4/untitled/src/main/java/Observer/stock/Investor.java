package Observer.stock;

import Observer.observer.Observer;

public class Investor implements Observer<Double> {
    private final String name;

    public Investor(String name) {
        this.name = name;
    }

    @Override
    public void update(Double newPrice) {
        System.out.printf("Investor %s notified: new price = %.2f\n", name, newPrice);
    }

    @Override
    public String toString() {
        return "Investor{" + name + '}';
    }
}

