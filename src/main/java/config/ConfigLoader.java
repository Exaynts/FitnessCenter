package main.java.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

// Загрузчик конфигурации из classpath.
// Файл ищется внутри JAR-артефакта или в target/classes, а не по пути на диске.
public class ConfigLoader {
    private final Properties properties;

    // Конструктор по умолчанию — читает основной файл
    public ConfigLoader() {
        this("application.properties");
    }

    // Конструктор с явным указанием имени ресурса (для dev/test профилей)
    public ConfigLoader(String resourceName) {
        properties = new Properties();
        // getResourceAsStream ищет файл в classpath:
        // 1) в target/classes (после mvn compile)
        // 2) внутри собранного fitness-app.jar
        try (InputStream in = getClass().getClassLoader()
                .getResourceAsStream(resourceName)) {
            if (in == null) {
                System.err.println("Предупреждение: ресурс '" + resourceName
                        + "' не найден в classpath. Используются значения по умолчанию.");
            } else {
                properties.load(in);
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения ресурса '" + resourceName + "': " + e.getMessage());
        }
    }

    // Получить строковый параметр с fallback-значением
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    // Получить целочисленный параметр с fallback-значением
    public int getIntProperty(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
}