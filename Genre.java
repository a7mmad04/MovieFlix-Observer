public class Genre extends Subject {
    private String name;
    private String state; // the name of the new movie

    public Genre(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getState() {
        return state;
    }

    // uploading a new movie changes the state
    public void setState(String state) {
        this.state = state;
        System.out.println("\nNew " + name + " movie uploaded: " + state);
        notifyObservers();
    }
}
