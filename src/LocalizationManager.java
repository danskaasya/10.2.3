import java.util.Locale;
import java.util.ResourceBundle;
import java.util.PropertyResourceBundle;
import java.net.URL;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;

public class LocalizationManager {
    private static LocalizationManager instance;
    private ResourceBundle bundle;
    private Locale currentLocale;
    
    private LocalizationManager() {
        this.currentLocale = new Locale("uk", "UA");
        loadBundle();
    }
    
    public static LocalizationManager getInstance() {
        if (instance == null) {
            instance = new LocalizationManager();
        }
        return instance;
    }
    
    private ResourceBundle loadFromClasspath(String resourcePath) {
        try {
            ClassLoader classLoader = LocalizationManager.class.getClassLoader();
            URL resourceUrl = classLoader.getResource(resourcePath);
            if (resourceUrl != null) {
                try (InputStream stream = resourceUrl.openStream()) {
                    return new PropertyResourceBundle(stream);
                }
            }
        } catch (Exception e) {
        }
        return null;
    }
    
    private ResourceBundle loadFromFileSystem(String fileName) {
        try {
            String[] possiblePaths = {
                "resources/location/" + fileName,
                "out/production/laba3/resources/location/" + fileName,
                "../resources/location/" + fileName,
                "../../resources/location/" + fileName
            };
            
            for (String path : possiblePaths) {
                File file = new File(path);
                if (file.exists() && file.isFile()) {
                    try (FileInputStream fis = new FileInputStream(file)) {
                        return new PropertyResourceBundle(fis);
                    }
                }
            }
        } catch (Exception e) {
        }
        return null;
    }
    
    private void loadBundle() {
        String localeSuffix = currentLocale.getLanguage();
        if (!currentLocale.getCountry().isEmpty()) {
            localeSuffix += "_" + currentLocale.getCountry();
        }
        
        String[] resourcePaths = {
            "location/messages_" + localeSuffix + ".properties",
            "location/messages_" + currentLocale.getLanguage() + ".properties",
            "resources/location/messages_" + localeSuffix + ".properties",
            "resources/location/messages_" + currentLocale.getLanguage() + ".properties"
        };
        
        for (String resourcePath : resourcePaths) {
            bundle = loadFromClasspath(resourcePath);
            if (bundle != null) {
                return;
            }
        }
        
        String[] fileNames = {
            "messages_" + localeSuffix + ".properties",
            "messages_" + currentLocale.getLanguage() + ".properties",
            "messages_uk.properties"
        };
        
        for (String fileName : fileNames) {
            bundle = loadFromFileSystem(fileName);
            if (bundle != null) {
                return;
            }
        }
        
        System.err.println("Критична помилка: не вдалося завантажити ресурси локалізації");
        System.err.println("Перевірте, чи файли messages_uk.properties та messages_en.properties знаходяться в classpath або в папці resources/location/");
        System.err.println("Поточний classpath: " + System.getProperty("java.class.path"));
        throw new RuntimeException("Не вдалося завантажити ресурси локалізації");
    }
    
    public void setLocale(Locale locale) {
        this.currentLocale = locale;
        loadBundle();
    }
    
    public void setLocale(String language) {
        if ("en".equalsIgnoreCase(language)) {
            setLocale(new Locale("en", "US"));
        } else {
            setLocale(new Locale("uk", "UA"));
        }
    }
    
    public String getString(String key) {
        try {
            return bundle.getString(key);
        } catch (Exception e) {
            return key;
        }
    }
    
    public Locale getCurrentLocale() {
        return currentLocale;
    }
    
    public String getCurrentLanguage() {
        return currentLocale.getLanguage();
    }
}

