public class User extends Observer {
    private String name;
    private String state;   // last movie received
    private Genre subject;  // genre that sent the notification

    public User(String name) {
        this.name = name;
    }

    // add a genre to favorites
    public void selectGenre(Genre genre) {
        genre.attach(this);
    }

    // remove a genre from favorites
    public void removeGenre(Genre genre) {
        genre.detach(this);
    }

    @Override
    public void update(Subject s) {
        subject = (Genre) s;
        state = subject.getState();
        System.out.println("Notification to " + name + ": " + state + " (" + subject.getName() + ")");
    }
}
