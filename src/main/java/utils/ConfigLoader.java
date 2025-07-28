package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class ConfigLoader {
    private Properties properties;

    public ConfigLoader() throws IOException {
        properties = new Properties();
        String configPath = "./src/main/resources/local repositories/config.properties";
        try (FileInputStream fis = new FileInputStream(configPath)) {
            properties.load(fis);
        }
        // Add the non-expiring token to the properties
        properties.setProperty("truckertools.bearerToken", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjbGllbnRfaWQiOiI0c3VxOHU0ZDc1NjhuZHVkaDRtMHM5aWc2ZSIsInZlcnNpb24iOjU0LCJpc3MiOiJodHRwczovL3FjLmV4dHJhY2suaW8iLCJzdWIiOiI0c3VxOHU0ZDc1NjhuZHVkaDRtMHM5aWc2ZSJ9.Jizucv3l_garh4_nQTw9Qgh_j9UpK7AXUB9L4wT1VxA");
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}