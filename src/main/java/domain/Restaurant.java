package domain;

public class Restaurant {
    private String name;
    private boolean isOpen;

    public Restaurant(String name, boolean isOpen) {
        this.name = name;
        this.isOpen = isOpen;
    }

    public String getName() { return name; }
    public boolean isOpen() { return isOpen; }
    @Override
    public String toString() {
        return "Restaurant{" +
                "name'" + name + '\'' +
                ", isOpen" +
                '}';

    }
}