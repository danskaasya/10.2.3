import java.io.*;
import java.util.Scanner;

public class FileTextUtils {
    private Logger logger;
    private LocalizationManager localization;
    
    public FileTextUtils() {
        this.logger = Logger.getInstance();
        this.localization = LocalizationManager.getInstance();
    }
    
    public String findLineWithMaxWords(String filePath) {
        try (Scanner scanner = new Scanner(new File(filePath))) {
            logger.debug("Аналіз файлу для пошуку рядка з максимальною кількістю слів: " + filePath);
            String maxLine = "";
            int maxWords = 0;
            int linesProcessed = 0;
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int wordCount = countWords(line);
                linesProcessed++;
                
                if (wordCount > maxWords) {
                    maxWords = wordCount;
                    maxLine = line;
                    logger.debug("Знайдено новий максимум: " + maxWords + " слів у рядку " + linesProcessed);
                }
            }
            
            logger.info("Аналіз завершено. Оброблено рядків: " + linesProcessed + ", максимум слів: " + maxWords);
            return maxLine.isEmpty() ? null : maxLine;
        } catch (FileNotFoundException e) {
            logger.error("Файл не знайдено: " + filePath, e);
            return null;
        } catch (IOException e) {
            logger.error("Помилка читання файлу: " + filePath, e);
            return null;
        }
    }
    
    private int countWords(String line) {
        if (line == null || line.trim().isEmpty()) {
            return 0;
        }
        String[] words = line.trim().split("\\s+");
        return words.length;
    }
    
    public String getMaxWordsLineInfo(String filePath) {
        String line = findLineWithMaxWords(filePath);
        if (line == null) {
            return null;
        }
        int wordCount = countWords(line);
        String format = localization.getString("main.maxWordsInfo").replace("{0}", String.valueOf(wordCount));
        return format + "\n" + line;
    }
}

