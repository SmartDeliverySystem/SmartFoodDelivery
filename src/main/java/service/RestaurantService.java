package service;

import domain.Restaurant;
import repository.RestaurantRepository;
import java.util.List;
import java.util.stream.Collectors;

public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<Restaurant> getOpenRestaurants() {
        return restaurantRepository.getAllRestaurants().stream()
                .filter(Restaurant::isOpen)
                .collect(Collectors.toList());
    }
}
