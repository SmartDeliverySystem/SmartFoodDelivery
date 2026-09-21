package org.example;

import domain.Menu;
import domain.Restaurant;
import repository.MenuRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import service.AuthService;
import service.MenuService;
import service.RestaurantService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize repositories and services
        UserRepository userRepository = new UserRepository();
        RestaurantRepository restaurantRepository = new RestaurantRepository();
        MenuRepository menuRepository = new MenuRepository();

        AuthService authService = new AuthService(userRepository);
        RestaurantService restaurantService = new RestaurantService(restaurantRepository);
        MenuService menuService = new MenuService(menuRepository);

        System.out.println("=== Smart Food Delivery System ===");
        System.out.println("--- US1.1 Login ---");
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (authService.login(email, password)) {
            System.out.println("Login Success!\n");

            System.out.println("--- US1.2 Available Open Restaurants ---");
            List<Restaurant> openRestaurants = restaurantService.getOpenRestaurants();
            if (openRestaurants.isEmpty()) {
                System.out.println("No open restaurants available.");
            } else {
                for (Restaurant r : openRestaurants) {
                    System.out.println("- " + r.getName());
                }
            }

            System.out.println("\n--- US1.3 Available Menu Items ---");
            List<Menu> availableMenu = menuService.getAvailableMenuItems();
            if (availableMenu.isEmpty()) {
                System.out.println("No available items.");
            } else {
                for (Menu item : availableMenu) {
                    System.out.printf("- %s | Price: $%.2f%n", item.getName(), item.getPrice());
                }
            }

        } else {
            System.out.println("Error: Invalid credentials!");
        }

        scanner.close();
    }
}