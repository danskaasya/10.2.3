import java.util.*;

public class BookController {
    private Book[] books;
    private Random random;
    private Logger logger;

    public BookController() {
        this.random = new Random();
        this.logger = Logger.getInstance();
        logger.debug("Ініціалізація BookController");
        initializeBooks();
        logger.info("BookController успішно ініціалізовано з " + books.length + " книгами");
    }

    private void initializeBooks() {
        String[] titles = {
            "1984", "Війна і мир", "Гаррі Поттер", "Володар кілець", "Анна Кареніна",
            "Маленький принц", "Дон Кіхот", "Гамлет", "Макбет", "Ромео і Джульєтта",
            "Фауст", "Божественна комедія", "Іліада", "Одіссея", "Енеїда"
        };

        String[] authors = {
            "Джордж Орвелл", "Лев Толстой", "Джоан Роулінг", "Джон Толкін", "Лев Толстой",
            "Антуан де Сент-Екзюпері", "Мігель де Сервантес", "Вільям Шекспір", "Вільям Шекспір", "Вільям Шекспір",
            "Йоганн Вольфганг фон Гете", "Данте Аліг'єрі", "Гомер", "Гомер", "Вергілій"
        };

        String[] publishers = {
            "А-ба-ба-га-ла-ма-га", "Фоліо", "А-Стрикс", "Клуб сімейного дозвілля", "Книжковий клуб",
            "Наш формат", "Країна мрій", "Віват", "Фабула", "Основи"
        };

        books = new Book[15];
        for (int i = 0; i < books.length; i++) {
            int year = 1950 + random.nextInt(74);
            int pages = 100 + random.nextInt(900);
            double price = 50 + random.nextInt(500);
            
            books[i] = new Book(
                titles[i],
                authors[i],
                publishers[i % publishers.length],
                year,
                pages,
                price
            );
        }
    }

    public List<Book> getBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> getBooksByPublisher(String publisher) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getPublisher().equalsIgnoreCase(publisher)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> getBooksAfterYear(int year) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getYear() > year) {
                result.add(book);
            }
        }
        return result;
    }

    public Book[] sortBooksByPublisher() {
        Book[] sortedBooks = books.clone();
        Arrays.sort(sortedBooks, (book1, book2) -> 
            book1.getPublisher().compareToIgnoreCase(book2.getPublisher()));
        return sortedBooks;
    }

    public Book[] getAllBooks() {
        return books.clone();
    }
    
    public void setBooks(Book[] books) {
        this.books = books != null ? books.clone() : new Book[0];
    }

    public String getRandomAuthor() {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        String[] authorArray = authors.toArray(new String[0]);
        return authorArray[random.nextInt(authorArray.length)];
    }

    public String getRandomPublisher() {
        Set<String> publishers = new HashSet<>();
        for (Book book : books) {
            publishers.add(book.getPublisher());
        }
        String[] publisherArray = publishers.toArray(new String[0]);
        return publisherArray[random.nextInt(publisherArray.length)];
    }

    public int getRandomYear() {
        return 1950 + random.nextInt(50);
    }
}