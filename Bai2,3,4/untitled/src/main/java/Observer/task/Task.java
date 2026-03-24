package Observer.task;

import Observer.observer.Observer;
import Observer.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Task implements Subject<Task.Status> {
    public enum Status { TODO, IN_PROGRESS, DONE }

    private final String id;
    private String description;
    private Status status;
    private final List<Observer<Status>> observers = new ArrayList<>();

    public Task(String id, String description) {
        this.id = id;
        this.description = description;
        this.status = Status.TODO;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status newStatus) {
        if (newStatus == null || this.status == newStatus) return;
        this.status = newStatus;
        notifyObservers(newStatus);
    }

    @Override
    public void registerObserver(Observer<Status> o) {
        if (o != null && !observers.contains(o)) observers.add(o);
    }

    @Override
    public void removeObserver(Observer<Status> o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Status event) {
        for (Observer<Status> o : new ArrayList<>(observers)) {
            o.update(event);
        }
    }
}

