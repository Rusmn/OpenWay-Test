package id.periplus.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class TestConfig {
    private static final String DEFAULT_BASE_URL = "https://www.periplus.com";
    private static final String DEFAULT_KEYWORD = "book";
    private static final Properties LOCAL_CONFIG = loadLocalConfig();

    private TestConfig() {
    }

    public static String baseUrl() {
        return readValue("baseUrl", "BASE_URL", DEFAULT_BASE_URL);
    }

    public static String searchKeyword() {
        return readValue("searchKeyword", "SEARCH_KEYWORD", DEFAULT_KEYWORD);
    }

    public static String email() {
        return requiredValue("email", "PERIPLUS_EMAIL");
    }

    public static String password() {
        return requiredValue("password", "PERIPLUS_PASSWORD");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(readValue("headless", "HEADLESS", "false"));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(20);
    }

    private static String readValue(String propertyName, String envName, String defaultValue) {
        String propertyValue = System.getProperty(propertyName);
        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue.trim();
        }

        String envValue = System.getenv(envName);
        if (envValue != null && !envValue.isBlank()) {
            return envValue.trim();
        }

        String configValue = LOCAL_CONFIG.getProperty(propertyName);
        if (configValue != null && !configValue.isBlank()) {
            return configValue.trim();
        }

        return defaultValue;
    }

    private static String requiredValue(String propertyName, String envName) {
        String value = readValue(propertyName, envName, null);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Credential belum diisi. Set " + envName + " atau isi " + propertyName + " di test.properties.");
        }
        return value;
    }

    private static Properties loadLocalConfig() {
        Properties properties = new Properties();

        try (InputStream inputStream = TestConfig.class.getClassLoader().getResourceAsStream("test.properties")) {
            if (inputStream != null) {
                properties.load(inputStream);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Gagal membaca test.properties.", exception);
        }

        return properties;
    }
}
