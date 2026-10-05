package domain;

public class OrderItem
{
    private  Menu menuItem;
    private  int quantity;
    public OrderItem(Menu menuItem, int quantity)
    {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }
    public Menu getMenuItem()
    {
        return menuItem;
    }

    public int getQuantity()
    {
        return quantity;
    }
public double getTotal()
{
    return menuItem.getPrice()*quantity;
}
}
