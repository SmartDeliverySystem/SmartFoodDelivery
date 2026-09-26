package repository;
import domain.Menu;
import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class MenuRepository
{
    private final String fileName = "menu.properties";


    public List<Menu> getAllMenuItems() {
        List<Menu> menuItems = new ArrayList<>();
        Properties properties = new Properties();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                System.err.println("File not found: " + fileName);
                return menuItems;
            }
            properties.load(inputStream);

            for (String itemName : properties.stringPropertyNames()) {
                String value = properties.getProperty(itemName); // Formats supported: "available,10.5" or "available"
                if (value != null) {
                    String[] parts = value.split(",");
                    String status = parts[0].trim();
                    double price = parts.length > 1 ? Double.parseDouble(parts[1].trim()) : 0.0;
                    boolean isAvailable = status.equalsIgnoreCase("available");
                    menuItems.add(new Menu(itemName, price, isAvailable));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading menu file: " + e.getMessage());
        }

        return menuItems;
    }
}