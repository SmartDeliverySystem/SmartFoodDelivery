package domain;

public class Menu {
    private String name;
    private double price;
    private boolean available;
    private String restaurantName;

    public Menu(String name, double price, boolean available, String restaurantName) {
        this.name = name;
        this.price = price;
        this.available = available;
        this.restaurantName = restaurantName;
        if (price < 0) {
            System.out.println("Menu Item Validation Error: Invalid menu configuration");
        }
    }

    public String getName() {
        if (name == null) {
            System.out.println("Menu Item Validation Error: Invalid menu configuration");
        }
        return name;
    }

    public double getPrice() { return price; }

    public boolean isAvailable() {
        if (!available) {
            System.out.println("Menu Item Validation Error: Invalid menu configuration");
        }
        return available;
    }

    public String getRestaurantName() { return restaurantName; }
}
