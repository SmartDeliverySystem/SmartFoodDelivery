package domain;
import org.junit.jupiter.api.Test;
import service.MenuService;
import domain.Menu;
import repository.MenuRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class MenuServiceTest
{
    @Test
    void testAvailableMenuItems()
    {
        MenuRepository repository = new MenuRepository();

        MenuService service = new MenuService(repository);

        List<Menu> items = service.getAvailableMenuItems();

        for (Menu item : items) {
            assertTrue(item.isAvailable());
        }
    }
    @Test
    void testMenuForRestaurant()
    {
        MenuRepository repository = new MenuRepository();
        MenuService service = new MenuService(repository);

        List<Menu> items =
                service.getAvailableMenuForRestaurant("PizzaHut");

        assertEquals(2, items.size());

        for (Menu item : items) {
            assertTrue(item.isAvailable());
            assertEquals("PizzaHut", item.getRestaurantName());
        }
    }
    @Test
    void testMenuForUnknownRestaurant() {
        MenuRepository repository = new MenuRepository();
        MenuService service = new MenuService(repository);

        List<Menu> items =
                service.getAvailableMenuForRestaurant("Tanourine");

        assertTrue(items.isEmpty());
    }

}

