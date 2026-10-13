package domain;
import org.junit.jupiter.api.Test;
import repository.RestaurantRepository;
import service.RestaurantService;
import domain.Restaurant;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RestaurantServiceTest
{
    @Test
    void getOpenRestaurants()
    {
        RestaurantRepository rs = new RestaurantRepository();

        RestaurantService service = new RestaurantService(rs);
        List<Restaurant> restaurants =service.getOpenRestaurants();
        assertEquals(4,restaurants.size());
        for(Restaurant R:restaurants)
        {
            assertTrue(R.isOpen());
        }

    }
}
