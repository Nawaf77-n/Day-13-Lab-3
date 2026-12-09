
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Store store = new Store();

        User user1 = new User("Nawaf", "nawaf@email.com");      // Users
        User user2 = new User("Ahmed", "ahmed@email.com");

        store.addUser(user1);
        store.addUser(user2);


        Book book1 = new Book("Clean Code", "Robert Martin", "111", 15.0, 10);

        Novel novel1 = new Novel("The Hobbit", "J.R.R. Tolkien", "222", 20.0, 5, "Fantasy");

        AcademicBook academicBook1 = new AcademicBook("Java Programming", "Nawaf", "333", 30.0, 3, "Computer Science");

        Movie movie1 = new Movie("Interstellar", "Christopher Nolan", "555", 15.0, 169);


        Music music1 = new Music("Song One", "Artist One", "666", 12.0, "Artist One");


        store.addMedia(book1);
        store.addMedia(novel1);
        store.addMedia(academicBook1);
        store.addMedia(movie1);
        store.addMedia(music1);

        System.out.println("Available Media:");

        for (Media media : store.displayMedias()) {
            System.out.println(media);
        }


        book1.addReview(new Review("Nawaf", 5, "Good book!"));
        book1.addReview(new Review("Ahmed", 4, "Very useful."));
        novel1.addReview(new Review("Sarah", 5, "Amazing story!"));

        System.out.println("\nBook Rating:");
        System.out.println(book1.getAverageRating());

        System.out.println("Is Bestseller? " + book1.isBestSeller());


        user1.addToCart(book1);         // Shopping Cart
        user1.addToCart(novel1);
        user1.addToCart(movie1);
        user1.addToCart(music1);


        user1.removeFromCart(music1);       // Remove item


        System.out.println("\nChecking out:");      // Checkout
        user1.checkout();


        System.out.println("\nPurchased Media:");

        for (Media media : user1.getPurchaseMediaList()) {       // Purchased media
            System.out.println(media.getTitle());
        }

        // Remaining stock
        System.out.println("\nRemaining Stock: " + book1.getStock());

        // Restock
        book1.restock(5);

        // Search book
        System.out.println("\nSearching for a book:");

        Book foundBook = store.searchBook("Clean Code");

        if (foundBook != null) {
            System.out.println(foundBook);
        } else {
            System.out.println("Book not found.");
        }

        // Similar movies
        System.out.println("\nSimilar Movies:");

        List<Movie> movieCatalog = new ArrayList<>();
        movieCatalog.add(movie1);

        List<Movie> similarMovies =
                movie1.recommendSimilarMovies(movieCatalog);

        for (Movie movie : similarMovies) {
            System.out.println(movie.getTitle());
        }

        // Music playlist
        System.out.println("\nMusic Playlist:");

        List<Music> musicCatalog = new ArrayList<>();
        musicCatalog.add(music1);

        List<Music> playlist =
                music1.generatePlaylist(musicCatalog);

        for (Music music : playlist) {
            System.out.println(music.getTitle());
        }
    }
}
