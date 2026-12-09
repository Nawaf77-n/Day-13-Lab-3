public class Store {

    private User[] users;
    private Media[] media;

    public Store() {
        users = new User[0];
        media = new Media[0];
    }

    public void addUser(User user) {

        User[] newUsers = new User[users.length + 1];

        for (int i = 0; i < users.length; i++) {
            newUsers[i] = users[i];
        }

        newUsers[users.length] = user;

        users = newUsers;
    }

    public User[] displayUsers() {
        return users;
    }

    public void addMedia(Media media) {

        Media[] newMedia = new Media[this.media.length + 1];

        for (int i = 0; i < this.media.length; i++) {
            newMedia[i] = this.media[i];
        }

        newMedia[this.media.length] = media;

        this.media = newMedia;
    }

    public Media[] displayMedias() {
        return media;
    }

    public Book searchBook(String title) {

        for (int i = 0; i < media.length; i++) {

            if (media[i] instanceof Book) {

                Book book = (Book) media[i];

                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
        }

        return null;
    }
}
