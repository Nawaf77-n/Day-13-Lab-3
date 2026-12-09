import java.util.ArrayList;
import java.util.List;
public class Movie extends Media {

    private int duration;

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void watch(User user) {
        user.addPurchasedMedia(this);

        System.out.println("Watching " + getTitle());
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {

        List<Movie> recommendations = new ArrayList<>();

        for (Movie movie : movieCatalog) {

            if (movie != this &&
                    movie.getAuteur().equalsIgnoreCase(getAuteur())) {

                recommendations.add(movie);
            }
        }

        return recommendations;
    }

    @Override
    public String getMediaType() {

        if (duration >= 120) {
            return "Long Movie";
        }

        return "Movie";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Duration: " + duration + " minutes" +
                ", Type: " + getMediaType();
    }
}
