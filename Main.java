public class Main {
    public static void main(String[] args) {
        Genre thriller = new Genre("Thriller");
        Genre horror = new Genre("Horror");
        Genre comedy = new Genre("Comedy");

        User ali = new User("Ali");
        User sara = new User("Sara");

        // users select their favorite genres
        ali.selectGenre(thriller);
        ali.selectGenre(horror);
        sara.selectGenre(horror);
        sara.selectGenre(comedy);

        horror.setState("The Conjuring");
        comedy.setState("The Mask");

        // Ali updates his favorites
        ali.removeGenre(horror);
        ali.selectGenre(comedy);

        horror.setState("Insidious");
        thriller.setState("Se7en");
        comedy.setState("Home Alone");
    }
}
