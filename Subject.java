import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    private List<Observer> observers = new ArrayList<Observer>();

    public void attach(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    // notify() is already used by Java, so we use notifyObservers()
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }
}
