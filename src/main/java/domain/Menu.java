package domain;

public class Menu {
    private String name;
    private double price;
    private boolean available;
    private String restaurantName; // إضافة اسم المطعم

    public Menu(String name, double price, boolean available, String restaurantName) {
        this.name = name;
        this.price = price;
        this.available = available;
        this.restaurantName = restaurantName;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public String getRestaurantName() { return restaurantName; }
}