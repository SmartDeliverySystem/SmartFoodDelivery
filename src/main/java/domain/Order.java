package domain;
import java.util.ArrayList;
import java.util.List;
public class Order
{
    private String CustomerEmail;
    private Restaurant restaurant;
    private List<OrderItem> items;
    private OrderStatus status;
   // private double total;
    private String deliveryAddress;
    public Order(String CustomerEmail,Restaurant restaurant,String deliveryAddress) {
        this.CustomerEmail = CustomerEmail;
        this.restaurant = restaurant;
        this.items = new ArrayList<>();
        this.deliveryAddress = deliveryAddress;
        this.status = OrderStatus.PENDING;
    }
   public void additems(OrderItem item)
    {
        items.add(item);

    }
    public double calculateTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }
    public void setStatus(OrderStatus status)
    {
        this.status=status;
    }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public String getCustomerEmail()
    {
        return CustomerEmail;
    }
public String getdeliveryAddress() {return deliveryAddress; }



}
