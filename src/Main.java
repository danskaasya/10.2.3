import java.util.List;
import java.util.Map;

public class Main {
    private static BookController controller;
    private static BookView view;
    private static FileManager fileManager;
    private static FileTextUtils fileTextUtils;
    private static HtmlTagCounter htmlTagCounter;
    private static Logger logger;
    private static LocalizationManager localization;

    public static void main(String[] args) {
        logger = Logger.getInstance();
        localization = LocalizationManager.getInstance();
        logger.info("Запуск програми");
        logger.debug("Ініціалізація компонентів MVC");
        
        controller = new BookController();
        view = new BookView();
        fileManager = new FileManager();
        fileTextUtils = new FileTextUtils();
        htmlTagCounter = new HtmlTagCounter();
        
        logger.info("Компоненти успішно ініціалізовано");
        logger.debug("Відображення початкового екрану");

        view.displaySectionHeader(localization.getString("main.title"));
        view.displayAllBooks(controller.getAllBooks());
        view.waitForEnter();
        
        logger.info("Демонстрація системи логування:");
        logger.debug("Це повідомлення DEBUG - НЕ видно (рівень консолі: INFO)");
        logger.info("Це повідомлення INFO - видно в консолі, НЕ в файлі");
        logger.warning("Це повідомлення WARNING - видно в консолі та файлі");
        logger.error("Це повідомлення ERROR - видно в консолі та файлі");
        logger.info("Налаштування логування: Консоль - INFO+, Файл - WARNING+");
        view.waitForEnter();

        boolean running = true;
        while (running) {
            try {
                logger.debug("Відображення меню");
                view.displayMenu();
                String choice = view.readLine().trim();
                logger.debug("Користувач обрав опцію: " + choice);

                switch (choice) {
                    case "1":
                        handleShowAllBooks();
                        break;
                    case "2":
                        handleSearchByAuthor();
                        break;
                    case "3":
                        handleSearchByPublisher();
                        break;
                    case "4":
                        handleSearchByYear();
                        break;
                    case "5":
                        handleSortByPublisher();
                        break;
                    case "6":
                        handleAutomaticSearch();
                        break;
                    case "7":
                        handleSaveBooks();
                        break;
                    case "8":
                        handleLoadBooks();
                        break;
                    case "9":
                        handleFindMaxWordsLine();
                        break;
                    case "10":
                        handleEncryption();
                        break;
                    case "11":
                        handleTagFrequency();
                        break;
                    case "12":
                        handleLanguageSelection();
                        break;
                    case "0":
                        running = false;
                        logger.info("Користувач вибрав вихід з програми");
                        view.displaySuccess(localization.getString("success.thanks"));
                        break;
                    default:
                        logger.warning("Некоректний вибір користувача: " + choice);
                        view.displayError(localization.getString("error.invalidChoice"));
                }

                if (running) {
                    view.waitForEnter();
                }
            } catch (Exception e) {
                logger.error("Критична помилка в головному циклі", e);
                view.displayError(localization.getString("main.error") + " " + e.getMessage());
                view.waitForEnter();
            }
        }

        logger.info("Завершення роботи програми");
        logger.close();
        view.close();
    }

    private static void handleShowAllBooks() {
        logger.info("Відображення всіх книг");
        logger.debug("Кількість книг: " + controller.getAllBooks().length);
        view.displayAllBooks(controller.getAllBooks());
    }

    private static void handleSearchByAuthor() {
        logger.info("Пошук книг за автором");
        String author = view.inputAuthor();
        logger.debug("Шукаємо автора: " + author);
        List<Book> books = controller.getBooksByAuthor(author);
        logger.info("Знайдено книг: " + books.size());
        view.displayBooks(books, localization.getString("main.booksByAuthor") + " " + author);
    }

    private static void handleSearchByPublisher() {
        logger.info("Пошук книг за видавництвом");
        String publisher = view.inputPublisher();
        logger.debug("Шукаємо видавництво: " + publisher);
        List<Book> books = controller.getBooksByPublisher(publisher);
        logger.info("Знайдено книг: " + books.size());
        view.displayBooks(books, localization.getString("main.booksByPublisher") + " " + publisher);
    }

    private static void handleSearchByYear() {
        logger.info("Пошук книг за роком");
        int year = view.inputYear();
        logger.debug("Шукаємо книги після року: " + year);
        List<Book> books = controller.getBooksAfterYear(year);
        logger.info("Знайдено книг: " + books.size());
        String title = localization.getString("main.booksAfterYear").replace("{0}", String.valueOf(year));
        view.displayBooks(books, title);
    }

    private static void handleSortByPublisher() {
        logger.info("Сортування книг за видавництвами");
        view.displaySuccess(localization.getString("success.sorting"));
        Book[] sortedBooks = controller.sortBooksByPublisher();
        logger.debug("Сортування завершено успішно");
        view.displayAllBooks(sortedBooks);
    }

    private static void handleAutomaticSearch() {
        logger.info("Запуск автоматичного пошуку з випадковими даними");
        view.displaySectionHeader(localization.getString("section.autoSearch"));

        String randomAuthor = controller.getRandomAuthor();
        logger.debug("Випадковий автор: " + randomAuthor);
        List<Book> booksByAuthor = controller.getBooksByAuthor(randomAuthor);
        logger.info("Знайдено книг за автором: " + booksByAuthor.size());
        view.displayBooks(booksByAuthor, localization.getString("main.booksByAuthorRandom") + " " + randomAuthor);

        String randomPublisher = controller.getRandomPublisher();
        logger.debug("Випадкове видавництво: " + randomPublisher);
        List<Book> booksByPublisher = controller.getBooksByPublisher(randomPublisher);
        logger.info("Знайдено книг за видавництвом: " + booksByPublisher.size());
        view.displayBooks(booksByPublisher, localization.getString("main.booksByPublisherRandom") + " " + randomPublisher);

        int randomYear = controller.getRandomYear();
        logger.debug("Випадковий рік: " + randomYear);
        List<Book> booksAfterYear = controller.getBooksAfterYear(randomYear);
        logger.info("Знайдено книг після року: " + booksAfterYear.size());
        view.displayBooks(booksAfterYear, localization.getString("main.booksAfterYearRandom") + " " + randomYear);
    }
    
    private static void handleSaveBooks() {
        try {
            logger.info("Спроба збереження книг у файл");
            view.displaySectionHeader(localization.getString("section.saveBooks"));
            String filePath = view.inputFilePath();
            
            if (filePath == null || filePath.trim().isEmpty()) {
                logger.warning("Спроба збереження з порожнім шляхом до файлу");
                view.displayError(localization.getString("error.emptyFilePath"));
                return;
            }
            
            logger.debug("Шлях до файлу: " + filePath);
            Book[] books = controller.getAllBooks();
            logger.debug("Кількість книг для збереження: " + books.length);
            boolean success = fileManager.saveBooks(books, filePath);
            
            if (success) {
                logger.info("Книги успішно збережено у файл: " + filePath);
                view.displaySuccess(localization.getString("success.booksSaved") + " " + filePath);
            } else {
                logger.error("Не вдалося зберегти книги у файл: " + filePath);
                view.displayError(localization.getString("main.saveFailed"));
            }
        } catch (Exception e) {
            logger.error("Помилка при збереженні книг", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
    
    private static void handleLoadBooks() {
        try {
            logger.info("Спроба завантаження книг з файлу");
            view.displaySectionHeader(localization.getString("section.loadBooks"));
            String filePath = view.inputFilePath();
            
            if (filePath == null || filePath.trim().isEmpty()) {
                logger.warning("Спроба завантаження з порожнім шляхом до файлу");
                view.displayError(localization.getString("error.emptyFilePath"));
                return;
            }
            
            logger.debug("Шлях до файлу: " + filePath);
            Book[] books = fileManager.loadBooks(filePath);
            
            if (books != null) {
                logger.info("Книги успішно завантажено з файлу: " + filePath);
                logger.debug("Завантажено книг: " + books.length);
                view.displaySuccess(localization.getString("success.booksLoaded") + " " + filePath);
                view.displayAllBooks(books);
                controller.setBooks(books);
            } else {
                logger.error("Не вдалося завантажити книги з файлу: " + filePath);
                view.displayError(localization.getString("main.loadFailed"));
            }
        } catch (Exception e) {
            logger.error("Помилка при завантаженні книг", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
    
    private static void handleFindMaxWordsLine() {
        try {
            logger.info("Пошук рядка з максимальною кількістю слів");
            view.displaySectionHeader(localization.getString("section.findMaxWords"));
            String filePath = view.inputFilePath();
            
            if (filePath == null || filePath.trim().isEmpty()) {
                logger.warning("Спроба пошуку з порожнім шляхом до файлу");
                view.displayError(localization.getString("error.emptyFilePath"));
                return;
            }
            
            logger.debug("Аналіз файлу: " + filePath);
            String info = fileTextUtils.getMaxWordsLineInfo(filePath);
            
            if (info != null) {
                logger.info("Рядок з максимальною кількістю слів знайдено");
                System.out.println("\n" + info);
            } else {
                logger.warning("Не вдалося знайти рядок або файл порожній: " + filePath);
                view.displayError(localization.getString("main.findFailed"));
            }
        } catch (Exception e) {
            logger.error("Помилка при обробці файлу", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
    
    private static void handleEncryption() {
        try {
            logger.info("Запуск операції шифрування/дешифрування");
            view.displaySectionHeader(localization.getString("section.encryption"));
            
            boolean isEncrypt = view.chooseEncryptOrDecrypt();
            logger.debug("Режим: " + (isEncrypt ? "Шифрування" : "Дешифрування"));
            char keyChar = view.inputKeyChar();
            logger.debug("Ключовий символ: " + keyChar);
            
            String inputPath = view.inputFilePath();
            if (inputPath == null || inputPath.trim().isEmpty()) {
                logger.warning("Порожній шлях до вхідного файлу");
                view.displayError(localization.getString("error.emptyFilePath"));
                return;
            }
            
            System.out.print(localization.getString("input.outputFile") + " ");
            String outputPath = view.readLine().trim();
            if (outputPath == null || outputPath.trim().isEmpty()) {
                logger.warning("Порожній шлях до вихідного файлу");
                view.displayError(localization.getString("error.emptyFilePath"));
                return;
            }
            
            logger.debug("Вхідний файл: " + inputPath + ", Вихідний файл: " + outputPath);
            EncryptionFilter encryption = new EncryptionFilter(keyChar);
            boolean success;
            
            if (isEncrypt) {
                success = encryption.encryptFile(inputPath, outputPath);
                if (success) {
                    logger.info("Файл успішно зашифровано: " + outputPath);
                    view.displaySuccess(localization.getString("success.fileEncrypted") + " " + outputPath);
                } else {
                    logger.error("Не вдалося зашифрувати файл: " + inputPath);
                    view.displayError(localization.getString("main.encryptFailed"));
                }
            } else {
                success = encryption.decryptFile(inputPath, outputPath);
                if (success) {
                    logger.info("Файл успішно розшифровано: " + outputPath);
                    view.displaySuccess(localization.getString("success.fileDecrypted") + " " + outputPath);
                } else {
                    logger.error("Не вдалося розшифрувати файл: " + inputPath);
                    view.displayError(localization.getString("main.decryptFailed"));
                }
            }
        } catch (Exception e) {
            logger.error("Помилка при шифруванні/дешифруванні", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
    
    private static void handleTagFrequency() {
        try {
            logger.info("Підрахунок частоти тегів на веб-сторінці");
            view.displaySectionHeader(localization.getString("section.tagFrequency"));
            String url = view.inputURL();
            
            if (url == null || url.trim().isEmpty()) {
                logger.warning("Порожній URL");
                view.displayError(localization.getString("error.emptyUrl"));
                return;
            }
            
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
                logger.debug("Додано протокол до URL: " + url);
            }
            
            logger.debug("Аналіз URL: " + url);
            Map<String, Integer> tagCount = htmlTagCounter.countTags(url);
            
            if (tagCount != null && !tagCount.isEmpty()) {
                logger.info("Теги успішно підраховано. Унікальних тегів: " + tagCount.size());
                System.out.println(htmlTagCounter.getTagStatistics(url));
                
                System.out.println("\n--- " + localization.getString("main.tagStatsLexicographic") + " ---");
                htmlTagCounter.printTagsLexicographic(tagCount);
                
                System.out.println("\n--- " + localization.getString("main.tagStatsFrequency") + " ---");
                htmlTagCounter.printTagsByFrequency(tagCount);
            } else {
                logger.error("Не вдалося отримати дані з URL або теги не знайдено: " + url);
                view.displayError(localization.getString("main.urlFailed"));
            }
        } catch (Exception e) {
            logger.error("Помилка при обробці URL", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
    
    private static void handleLanguageSelection() {
        try {
            logger.info("Вибір мови інтерфейсу");
            int choice = view.chooseLanguage();
            
            if (choice == 2) {
                localization.setLocale("en");
                logger.info("Мову змінено на англійську");
            } else {
                localization.setLocale("uk");
                logger.info("Мову змінено на українську");
            }
            
            view.displaySuccess(localization.getString("main.languageChanged"));
        } catch (Exception e) {
            logger.error("Помилка при зміні мови", e);
            view.displayError(localization.getString("main.error") + " " + e.getMessage());
        }
    }
}