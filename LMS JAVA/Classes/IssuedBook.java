package Classes;

public class IssuedBook {
    private String title;
    private String ISBN;
    private String authorName;
    private double unitPrice;
    private int quantity;


    public IssuedBook(String title, String ISBN, String authorName, double unitPrice, int quantity) {
        this.title = title;
        this.ISBN = ISBN;
        this.authorName = authorName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Title: " + title +
                "\nISBN: " + ISBN +
                "\nAuthor: " + authorName +
                "\nUnit Price: " + unitPrice +
                "\nQuantity: " + quantity;
    }
}
