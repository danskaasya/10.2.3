import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    public enum Level {
        DEBUG(0),
        INFO(1),
        WARNING(2),
        ERROR(3);
        
        private final int priority;
        
        Level(int priority) {
            this.priority = priority;
        }
        
        public int getPriority() {
            return priority;
        }
    }
    
    private static Logger instance;
    private Level consoleLevel;
    private Level fileLevel;
    private String logFilePath;
    private PrintWriter fileWriter;
    private DateTimeFormatter dateFormatter;
    
    private Logger() {
        this.consoleLevel = Level.INFO;
        this.fileLevel = Level.WARNING;
        this.logFilePath = "application.log";
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        try {
            FileWriter fw = new FileWriter(logFilePath, true);
            this.fileWriter = new PrintWriter(new BufferedWriter(fw), true);
        } catch (IOException e) {
            System.err.println("Помилка створення файлу логування: " + e.getMessage());
        }
    }
    
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    public void setConsoleLevel(Level level) {
        this.consoleLevel = level;
    }
    
    public void setFileLevel(Level level) {
        this.fileLevel = level;
    }
    
    public void setLogFilePath(String path) {
        this.logFilePath = path;
        try {
            if (fileWriter != null) {
                fileWriter.close();
            }
            FileWriter fw = new FileWriter(logFilePath, true);
            this.fileWriter = new PrintWriter(new BufferedWriter(fw), true);
        } catch (IOException e) {
            System.err.println("Помилка зміни файлу логування: " + e.getMessage());
        }
    }
    
    private void log(Level level, String message, Throwable throwable) {
        String timestamp = LocalDateTime.now().format(dateFormatter);
        String logMessage = String.format("[%s] [%s] %s", timestamp, level.name(), message);
        
        if (level.getPriority() >= consoleLevel.getPriority()) {
            if (level == Level.ERROR) {
                System.err.println(logMessage);
            } else {
                System.out.println(logMessage);
            }
            
            if (throwable != null) {
                throwable.printStackTrace();
            }
        }
        
        if (fileWriter != null && level.getPriority() >= fileLevel.getPriority()) {
            fileWriter.println(logMessage);
            if (throwable != null) {
                throwable.printStackTrace(fileWriter);
            }
            fileWriter.flush();
        }
    }
    
    public void debug(String message) {
        log(Level.DEBUG, message, null);
    }
    
    public void info(String message) {
        log(Level.INFO, message, null);
    }
    
    public void warning(String message) {
        log(Level.WARNING, message, null);
    }
    
    public void error(String message) {
        log(Level.ERROR, message, null);
    }
    
    public void error(String message, Throwable throwable) {
        log(Level.ERROR, message, throwable);
    }
    
    public void close() {
        if (fileWriter != null) {
            fileWriter.close();
        }
    }
}

