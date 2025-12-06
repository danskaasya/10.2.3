import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private Logger logger;
    
    public FileManager() {
        this.logger = Logger.getInstance();
    }
    
    public boolean saveBooks(Book[] books, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filePath))) {
            logger.debug("Збереження " + books.length + " книг у файл: " + filePath);
            oos.writeObject(books);
            logger.info("Книги успішно збережено у файл: " + filePath);
            return true;
        } catch (IOException e) {
            logger.error("Помилка збереження файлу: " + filePath, e);
            return false;
        }
    }
    
    public Book[] loadBooks(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filePath))) {
            logger.debug("Завантаження книг з файлу: " + filePath);
            Book[] books = (Book[]) ois.readObject();
            logger.info("Книги успішно завантажено з файлу: " + filePath);
            return books;
        } catch (IOException | ClassNotFoundException e) {
            logger.error("Помилка читання файлу: " + filePath, e);
            return null;
        }
    }
    
    public boolean saveBooksList(List<Book> books, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filePath))) {
            logger.debug("Збереження списку з " + books.size() + " книг у файл: " + filePath);
            oos.writeObject(new ArrayList<>(books));
            logger.info("Список книг успішно збережено у файл: " + filePath);
            return true;
        } catch (IOException e) {
            logger.error("Помилка збереження файлу: " + filePath, e);
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
    public List<Book> loadBooksList(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filePath))) {
            logger.debug("Завантаження списку книг з файлу: " + filePath);
            List<Book> books = (List<Book>) ois.readObject();
            logger.info("Список книг успішно завантажено з файлу: " + filePath);
            return books;
        } catch (IOException | ClassNotFoundException e) {
            logger.error("Помилка читання файлу: " + filePath, e);
            return null;
        }
    }
}

