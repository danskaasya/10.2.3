import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class HtmlTagCounter {
    private Logger logger;
    
    public HtmlTagCounter() {
        this.logger = Logger.getInstance();
    }
    
    public Map<String, Integer> countTags(String urlString) {
        Map<String, Integer> tagCount = new HashMap<>();
        
        try {
            logger.debug("Підключення до URL: " + urlString);
            URL url = new URL(urlString);
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), "UTF-8"))) {
                
                logger.debug("Читання HTML контенту з URL");
                String line;
                StringBuilder html = new StringBuilder();
                int linesRead = 0;
                while ((line = reader.readLine()) != null) {
                    html.append(line).append("\n");
                    linesRead++;
                }
                logger.debug("Прочитано рядків: " + linesRead);
                
                logger.debug("Пошук HTML тегів у контенті");
                Pattern tagPattern = Pattern.compile("<([a-zA-Z][a-zA-Z0-9]*)[^>]*>", 
                                                     Pattern.CASE_INSENSITIVE);
                Matcher matcher = tagPattern.matcher(html.toString());
                
                int tagsFound = 0;
                while (matcher.find()) {
                    String tag = matcher.group(1).toLowerCase();
                    tagCount.put(tag, tagCount.getOrDefault(tag, 0) + 1);
                    tagsFound++;
                }
                logger.info("Знайдено тегів: " + tagsFound + ", унікальних: " + tagCount.size());
            }
        } catch (IOException e) {
            logger.error("Помилка читання URL: " + urlString, e);
            return null;
        }
        
        return tagCount;
    }
    
    public void printTagsLexicographic(Map<String, Integer> tagCount) {
        if (tagCount == null || tagCount.isEmpty()) {
            System.out.println("Теги не знайдено.");
            return;
        }
        
        System.out.println("\n=== ТЕГИ В ЛЕКСИКОГРАФІЧНОМУ ПОРЯДКУ (ЗРОСТАННЯ) ===");
        tagCount.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> 
                    System.out.printf("Тег: %-15s Частота: %d%n", 
                                    entry.getKey(), entry.getValue()));
    }
    
    public void printTagsByFrequency(Map<String, Integer> tagCount) {
        if (tagCount == null || tagCount.isEmpty()) {
            System.out.println("Теги не знайдено.");
            return;
        }
        
        System.out.println("\n=== ТЕГИ В ПОРЯДКУ ЗРОСТАННЯ ЧАСТОТИ ===");
        tagCount.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> 
                    System.out.printf("Тег: %-15s Частота: %d%n", 
                                    entry.getKey(), entry.getValue()));
    }
    
    public String getTagStatistics(String urlString) {
        Map<String, Integer> tagCount = countTags(urlString);
        if (tagCount == null) {
            return "Не вдалося отримати дані з URL.";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("Всього унікальних тегів: ").append(tagCount.size()).append("\n");
        result.append("Всього тегів: ").append(
            tagCount.values().stream().mapToInt(Integer::intValue).sum()).append("\n");
        
        return result.toString();
    }
}

