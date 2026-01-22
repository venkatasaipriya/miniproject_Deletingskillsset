

package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private final Properties properties = new Properties();

    //Loads configuration properties from the classpath
    public ConfigReader() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("Config.properties")) {
            if (is == null) {
                throw new RuntimeException("Config.properties not found in resources");
            }
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load Config.properties", e);
        }
    }

    public String get(String key) {
        return properties.getProperty(key);
    }

    public int getInt(String key, int defaultVal) {
        String val = properties.getProperty(key);
        try {
            return val != null ? Integer.parseInt(val) : defaultVal;
        } catch (NumberFormatException e) {
            return defaultVal;
        }
    }
}
