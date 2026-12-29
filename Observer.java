public abstract class Observer {
    // synchronize the observer's state with the subject's state
    public abstract void update(Subject s);
}
