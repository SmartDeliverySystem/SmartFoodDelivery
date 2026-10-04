package domain;

public class Restaurant {
    private String name;
    private boolean isOpen;
    private String deliveryZone;

    public Restaurant(String name, boolean isOpen,String deliveryZone) {
        this.name = name;
        this.isOpen = isOpen;
        this.deliveryZone=deliveryZone;
    }

    public String getName() { return name; }
    public boolean isOpen() { return isOpen; }
    public String getdeliveryZone() { return deliveryZone; }


}

/**  @Override
public String toString() {
return "Restaurant{" +
"name'" + name + '\'' +
", isOpen" +
'}';

}**/