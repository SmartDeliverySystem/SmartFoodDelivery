package domain;
import org.junit.jupiter.api.Test;
import repository.MenuRepository;
import domain.Menu;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MenuRepositoryTest
{
    @Test
void getAllMenuItems()
{
    MenuRepository r = new MenuRepository();
    List<Menu> M=r.getAllMenuItems();
    assertFalse(M.isEmpty());

}
@Test
        void getNameFood()

    {
        MenuRepository repository = new MenuRepository();

        List<Menu> menuItems = repository.getAllMenuItems();

        String pizza=null ;

        for (Menu item : menuItems) {
            if (item.getName().equalsIgnoreCase("pizza")) {
                pizza = item.getName();
                break;
            }
        }
        assertNotNull(pizza);
        assertEquals(4, menuItems.size());
    }
@Test
    void testMenuPrice()
{
    MenuRepository r = new MenuRepository();
    List<Menu> M=r.getAllMenuItems();
    for(Menu item:M)
    {
        if(item.getName().equalsIgnoreCase("PIZZA"))
        {

            assertEquals(200.0,item.getPrice());
        }
    }
}

}
