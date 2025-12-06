import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String author;
    private String publisher;
    private int year;
    private int pages;
    private double price;

    public Book(String title, String author, String publisher, int year, int pages, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public int getYear() { return year; }
    public int getPages() { return pages; }
    public double getPrice() { return price; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setYear(int year) { this.year = year; }
    public void setPages(int pages) { this.pages = pages; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        LocalizationManager loc = LocalizationManager.getInstance();
        String currency = loc.getCurrentLanguage().equals("en") ? "UAH" : "грн";
        return String.format("%s: %s, %s: %s, %s: %s, %s: %d, %s: %d, %s: %.2f %s",
                loc.getString("book.title"), title,
                loc.getString("book.author"), author,
                loc.getString("book.publisher"), publisher,
                loc.getString("book.year"), year,
                loc.getString("book.pages"), pages,
                loc.getString("book.price"), price, currency);
    }
}