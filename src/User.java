public class User {

    private String username;
    private String email;

    private Media[] purchaseMediaList;
    private Media[] shoppingCart;

    public User(String username, String email) {
        this.username = username;
        this.email = email;

        purchaseMediaList = new Media[0];
        shoppingCart = new Media[0];
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public Media[] getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public Media[] getShoppingCart() {
        return shoppingCart;
    }

    public void addToCart(Media media) {

        Media[] newCart = new Media[shoppingCart.length + 1];

        for (int i = 0; i < shoppingCart.length; i++) {
            newCart[i] = shoppingCart[i];
        }

        newCart[shoppingCart.length] = media;

        shoppingCart = newCart;
    }

    public void removeFromCart(Media media) {

        int index = -1;

        for (int i = 0; i < shoppingCart.length; i++) {
            if (shoppingCart[i] == media) {
                index = i;
                break;
            }
        }

        if (index != -1) {

            Media[] newCart = new Media[shoppingCart.length - 1];

            for (int i = 0, j = 0; i < shoppingCart.length; i++) {

                if (i != index) {
                    newCart[j] = shoppingCart[i];
                    j++;
                }
            }

            shoppingCart = newCart;
        }
    }

    public void addPurchasedMedia(Media media) {

        Media[] newPurchaseList =
                new Media[purchaseMediaList.length + 1];

        for (int i = 0; i < purchaseMediaList.length; i++) {
            newPurchaseList[i] = purchaseMediaList[i];
        }

        newPurchaseList[purchaseMediaList.length] = media;

        purchaseMediaList = newPurchaseList;
    }

    public void checkout() {

        for (int i = shoppingCart.length - 1; i >= 0; i--) {

            Media media = shoppingCart[i];

            if (media instanceof Book) {

                Book book = (Book) media;

                if (book.getStock() > 0) {
                    book.purchase(this);
                    removeFromCart(media);
                } else {
                    System.out.println(book.getTitle() + " is out of stock.");
                }

            } else {

                addPurchasedMedia(media);
                removeFromCart(media);

                System.out.println(media.getTitle() + " purchased successfully.");
            }
        }

        System.out.println("Checkout completed.");
    }
}
