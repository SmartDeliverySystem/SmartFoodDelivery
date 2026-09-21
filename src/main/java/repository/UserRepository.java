package repository;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class UserRepository {
    private final String fileName = "users.properties";

    public String getPasswordByEmail(String email) {
        Properties properties = new Properties();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                System.err.println("File not found: " + fileName);
                return null;
            }
            properties.load(inputStream);
            return properties.getProperty(email);
        } catch (IOException e) {
            System.err.println("Error reading users file: " + e.getMessage());
            return null;
        }
    }
}