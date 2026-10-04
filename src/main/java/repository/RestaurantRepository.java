package repository;

import domain.Restaurant;
import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class RestaurantRepository {
    private final String fileName = "Rest.properties";

    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        Properties properties = new Properties();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                System.err.println("File not found: " + fileName);
                return restaurants;
            }
            properties.load(inputStream);

            for (String restaurantName : properties.stringPropertyNames())
            {
                String value = properties.getProperty(restaurantName);
                if (value != null) {
                    String[] parts = value.split(",");
                    String state = parts[0].trim();
                    String deliveryZone = parts.length > 1 ? parts[1].trim() : "";
                    boolean isOpen = state.equalsIgnoreCase("open");
                    restaurants.add(new Restaurant(restaurantName, isOpen, deliveryZone));
                }
               /** String state = properties.getProperty(restaurantName);
                boolean isOpen = state != null && state.equalsIgnoreCase("open");
                restaurants.add(new Restaurant(restaurantName, isOpen));**/
            }
        } catch (IOException e) {
            System.err.println("Error reading restaurants file: " + e.getMessage());
        }

        return restaurants;
    }
}