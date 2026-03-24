package Observer.task;

import Observer.observer.Observer;

public class TeamMember implements Observer<Task.Status> {
    private final String name;

    public TeamMember(String name) {
        this.name = name;
    }

    @Override
    public void update(Task.Status newStatus) {
        System.out.printf("TeamMember %s notified: task status = %s\n", name, newStatus);
    }

    @Override
    public String toString() {
        return "TeamMember{" + name + '}';
    }
}

