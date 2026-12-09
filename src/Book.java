public class Book extends Media {

    private int stock;
    private Review[] reviews;

    public Book (String title, String auteur, String ISBN, double price, int stock) {
        super (title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = new Review[0];
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setReviews(Review[] reviews) {
        this.reviews = reviews;
    }

    public Review[] getReviews() {
        return reviews;
    }

    public void addReview (Review r) {
        Review[] newReviews = new Review[reviews.length + 1];

        for (int i = 0; i <= reviews.length - 1; i++) {
            newReviews[i] = reviews[i];
        }
        newReviews[reviews.length] = r;

        reviews = newReviews;
    }

    public double getAverageRating() {

        if (reviews.length == 0) {
            return 0.0;
        }

        int total = 0;

        for (int i = 0; i < reviews.length; i++) {
            total += reviews[i].getRating();
        }

        return (double) total / reviews.length;
    }

    public void purchase(User user) {

        if (stock > 0) {
            user.addPurchasedMedia(this);
            stock--;

            System.out.println(getTitle() + " purchased successfully.");
        } else {
            System.out.println(getTitle() + " is out of stock.");
        }
    }


    public boolean isBestSeller() {
        if (getAverageRating() >= 4.5) {
            return true;
        }
        else {
            return false;
        }
    }

    public void restock(int quantity) {

        if (quantity > 0) {
            stock += quantity;

            System.out.println(quantity + " copies of "
                    + getTitle() + " added to stock.");
        }
    }

    @Override
    public String getMediaType() {
        if (isBestSeller()) {
            return "Bestselling book";
        }
        else {
            return "Book";
        }
    }

    public String toString () {
        return super.toString() +
                ", Stock: " + getStock() +
                ", Average rating: " + getAverageRating() +
                ", Type: " + getMediaType();
    }
}
