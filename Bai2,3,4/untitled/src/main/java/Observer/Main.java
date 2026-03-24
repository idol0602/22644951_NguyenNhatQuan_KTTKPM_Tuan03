package Observer;

import Observer.stock.Stock;
import Observer.stock.Investor;
import Observer.task.Task;
import Observer.task.TeamMember;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Stock / Investor Observer Demo ---");

        Stock apple = new Stock("AAPL", 150.00);
        Investor inv1 = new Investor("Alice");
        Investor inv2 = new Investor("Bob");

        apple.registerObserver(inv1);
        apple.registerObserver(inv2);

        // Price changes
        apple.setPrice(151.50);
        apple.setPrice(148.75);

        // Bob unsubscribes
        apple.removeObserver(inv2);
        apple.setPrice(155.00);

        System.out.println();
        System.out.println("--- Task / TeamMember Observer Demo ---");

        Task task = new Task("T-1001", "Implement Observer Pattern demo");
        TeamMember tm1 = new TeamMember("Charlie");
        TeamMember tm2 = new TeamMember("Diana");

        task.registerObserver(tm1);
        task.registerObserver(tm2);

        task.setStatus(Task.Status.IN_PROGRESS);
        task.setStatus(Task.Status.DONE);

        // Diana leaves the project
        task.removeObserver(tm2);
        task.setStatus(Task.Status.TODO);
    }
}