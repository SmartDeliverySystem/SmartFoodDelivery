package domain;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import domain.Menu;
import domain.Restaurant;
import domain.Order;
import domain.OrderItem;
import service.OrderService;
import domain.OrderStatus;
public class OrderServiceTest
{
    @Test
    void testCheckOrderSuccessfully()
    {
        Menu menu = new Menu("Pizza", 12.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "Nablus"
        );
        Order result = service.checkOrder();
        assertNotNull(result);
        assertEquals(order, result);
    }

    @Test
    void testCheckOrderRestaurantClosed()
    {
        Menu menu = new Menu("Pizza", 12.0, true, "Elite");

        Restaurant restaurant =
                new Restaurant("Elite", false, "Nablus");

        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );

        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);

        OrderService service = new OrderService(
                order,
                restaurant,
                "Nablus"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.checkOrder()
        );
    }
    @Test
    void OrderisEmpty()
    {

        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );
        OrderService service = new OrderService(
                order,
                restaurant,
                "Nablus"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> service.checkOrder()
        );
    }
    @Test
    void testCheckOrderInvalidQuantity() {
        Menu menu = new Menu("Pizza", 12.0, true, "Elite");

        Restaurant restaurant =
                new Restaurant("Elite", true, "Nablus");

        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );
        OrderItem item = new OrderItem(menu, -1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "Nablus"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> service.checkOrder()
        );
    }



    @Test
    void testCancelPendingOrder() {
        Restaurant restaurant =
                new Restaurant("Elite", true, "Nablus");

        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );

        OrderService service = new OrderService(
                order,
                restaurant,
                "Nablus"
        );

        assertEquals(OrderStatus.PENDING, order.getStatus());

        service.cancelOrder();

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }
    @Test
    void CheckMinimumOrder()
    {
        Menu menu = new Menu("Pizza", 5.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "Nablus"
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "nablus"
        );
        double total=order.calculateTotal();
assertTrue(total<10.0);
    }

    @Test
    void EmptyDeliveryAddress()
    {
        Menu menu = new Menu("Pizza", 20.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                null
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                null
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> service.checkOrder()
        );
    }

    @Test
    void OutsideDeliveryZone()
    {
        Menu menu = new Menu("Pizza", 20.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "jenin"
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "jenin"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> service.checkOrder()
        );
    }
    @Test
    void UpdateStatus()
    {
        Menu menu = new Menu("Pizza", 20.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "jenin"
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "jenin"
        );

        order.setStatus(OrderStatus.DELIVERED);
        assertThrows(
                IllegalArgumentException.class,
                () -> service.UpdateStatus(order,OrderStatus.PENDING)
        );
        order.setStatus(OrderStatus.PENDING);
        service.UpdateStatus(order,OrderStatus.CONFIRMED);
        OrderStatus actual=order.getStatus();
        assertEquals(OrderStatus.CONFIRMED,actual);

    }
    @Test
    void InValidTransition()
    {
        Menu menu = new Menu("Pizza", 20.0, true, "Elite");
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order(
                "qais@example.com",
                restaurant,
                "jenin"
        );
        OrderItem item = new OrderItem(menu, 1);
        order.additems(item);
        OrderService service = new OrderService(
                order,
                restaurant,
                "jenin"
        );
        order.setStatus(OrderStatus.CONFIRMED);
        assertThrows(
                IllegalArgumentException.class,
                () -> service.UpdateStatus(order,OrderStatus.READY)
        );
    }

}
