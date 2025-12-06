import java.util.List;
import java.util.Scanner;

public class BookView {
    private Scanner scanner;
    private LocalizationManager localization;

    public BookView() {
        this.scanner = new Scanner(System.in);
        this.localization = LocalizationManager.getInstance();
    }

    public void displayMenu() {
        System.out.println("\n=== " + localization.getString("menu.title") + " ===");
        System.out.println("1. " + localization.getString("menu.option1"));
        System.out.println("2. " + localization.getString("menu.option2"));
        System.out.println("3. " + localization.getString("menu.option3"));
        System.out.println("4. " + localization.getString("menu.option4"));
        System.out.println("5. " + localization.getString("menu.option5"));
        System.out.println("6. " + localization.getString("menu.option6"));
        System.out.println("7. " + localization.getString("menu.option7"));
        System.out.println("8. " + localization.getString("menu.option8"));
        System.out.println("9. " + localization.getString("menu.option9"));
        System.out.println("10. " + localization.getString("menu.option10"));
        System.out.println("11. " + localization.getString("menu.option11"));
        System.out.println("12. " + localization.getString("menu.option12"));
        System.out.println("0. " + localization.getString("menu.option0"));
        System.out.print(localization.getString("menu.choose") + " ");
    }

    public void displayAllBooks(Book[] books) {
        System.out.println("\n=== " + localization.getString("books.all") + " ===");
        if (books.length == 0) {
            System.out.println(localization.getString("books.notFound"));
            return;
        }
        
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
        System.out.println(localization.getString("books.total") + " " + books.length);
    }

    public void displayBooks(List<Book> books, String title) {
        System.out.println("\n=== " + title + " ===");
        if (books.isEmpty()) {
            System.out.println(localization.getString("books.notFound"));
            return;
        }
        
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.println(localization.getString("books.found") + " " + books.size());
    }

    public String inputAuthor() {
        System.out.print(localization.getString("input.author") + " ");
        return scanner.nextLine().trim();
    }

    public String inputPublisher() {
        System.out.print(localization.getString("input.publisher") + " ");
        return scanner.nextLine().trim();
    }

    public int inputYear() {
        System.out.print(localization.getString("input.year") + " ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println(localization.getString("error.invalidYear"));
            return 2000;
        }
    }

    public void displayError(String message) {
        System.out.println(localization.getString("error.prefix") + " " + message);
    }

    public void displaySuccess(String message) {
        System.out.println(localization.getString("success.prefix") + " " + message);
    }

    public void waitForEnter() {
        System.out.print("\n" + localization.getString("wait.enter") + " ");
        scanner.nextLine();
    }

    public void displaySectionHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));
    }

    public String readLine() {
        return scanner.nextLine();
    }

    public String inputFilePath() {
        System.out.print(localization.getString("input.filePath") + " ");
        return scanner.nextLine().trim();
    }
    
    public String inputURL() {
        System.out.print(localization.getString("input.url") + " ");
        return scanner.nextLine().trim();
    }
    
    public char inputKeyChar() {
        System.out.print(localization.getString("input.keyChar") + " ");
        try {
            String input = scanner.nextLine().trim();
            if (input.length() > 0) {
                return input.charAt(0);
            }
            return 'A';
        } catch (Exception e) {
            System.out.println(localization.getString("error.invalidChar"));
            return 'A';
        }
    }
    
    public boolean chooseEncryptOrDecrypt() {
        System.out.println("1. " + localization.getString("encrypt.option1"));
        System.out.println("2. " + localization.getString("encrypt.option2"));
        System.out.print(localization.getString("encrypt.choose") + " ");
        try {
            String choice = scanner.nextLine().trim();
            return choice.equals("1");
        } catch (Exception e) {
            return true;
        }
    }
    
    public int chooseLanguage() {
        displaySectionHeader(localization.getString("section.languageSelection"));
        System.out.println(localization.getString("language.current") + " " + 
                          (localization.getCurrentLanguage().equals("uk") ? 
                           localization.getString("language.option1") : 
                           localization.getString("language.option2")));
        System.out.println("1. " + localization.getString("language.option1"));
        System.out.println("2. " + localization.getString("language.option2"));
        System.out.print(localization.getString("language.choose") + " ");
        try {
            String choice = scanner.nextLine().trim();
            return Integer.parseInt(choice);
        } catch (Exception e) {
            return 1;
        }
    }
    
    public void close() {
        scanner.close();
    }
}