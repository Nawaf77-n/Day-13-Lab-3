import java.util.ArrayList;
import java.util.List;
public class Music extends Media {

    private String artist;

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void listen(User user) {
        user.addPurchasedMedia(this);

        System.out.println("Listening to " + getTitle());
    }

    public List<Music> generatePlaylist(List<Music> musicCatalog) {

        List<Music> playlist = new ArrayList<>();

        for (Music music : musicCatalog) {

            if (music != this &&
                    music.getArtist().equalsIgnoreCase(artist)) {

                playlist.add(music);
            }
        }

        return playlist;
    }

    @Override
    public String getMediaType() {

        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Artist: " + artist +
                ", Type: " + getMediaType();
    }
}
