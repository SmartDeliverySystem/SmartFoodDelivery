package domain;
import repository.RestaurantRepository;
import org.junit.jupiter.api.Test;
import domain.Restaurant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class RestaurantRepositoryTest
{
    @Test
    void isNotEmpty()
    {
        RestaurantRepository res =new   RestaurantRepository();
        List<Restaurant> R=res.getAllRestaurants();
        assertFalse(R.isEmpty());

    }
    @Test
    void ResearchRestaurant()
{
    RestaurantRepository res =new   RestaurantRepository();
    List<Restaurant> R=res.getAllRestaurants();
    String name=null;
    for(Restaurant rs: R)
    {
if(rs.getName().equalsIgnoreCase("Ennab"))
        {
            name=rs.getName();
            break;

        }
    }
    assertEquals("Ennab",name);

}
}

