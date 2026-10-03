package org.example;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import repository.MenuRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import service.AuthService;
import service.MenuService;
import service.OrderService;
import service.RestaurantService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Initialize repositories
        UserRepository userRepository = new UserRepository();
        RestaurantRepository restaurantRepository = new RestaurantRepository();
        MenuRepository menuRepository = new MenuRepository();

        // Initialize services
        AuthService authService = new AuthService(userRepository);
        RestaurantService restaurantService =
                new RestaurantService(restaurantRepository);
        MenuService menuService =
                new MenuService(menuRepository);

        System.out.println("=== Smart Food Delivery System ===");


        // US1.1 Login


        System.out.println("--- US1.1 Login ---");

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (!authService.login(email, password)) {
            System.out.println("Login Failed!");
            scanner.close();
            return;
        }

        System.out.println("Login Success!\n");



        // US1.2 Available Restaurants


        System.out.println("--- US1.2 Available Open Restaurants ---");

        List<Restaurant> openRestaurants =
                restaurantService.getOpenRestaurants();

        if (openRestaurants.isEmpty()) {
            System.out.println("No open restaurants available.");
            scanner.close();
            return;
        }

        int number = 1;

        for (Restaurant restaurant : openRestaurants) {
            System.out.println(
                    number + ". " + restaurant.getName()
            );
            number++;
        }

        System.out.print("Choose restaurant: ");
        int restaurantChoice = scanner.nextInt();

        // Get selected restaurant
        Restaurant selectedRestaurant =
                openRestaurants.get(restaurantChoice - 1);

        System.out.println(
                "\nYou selected: " + selectedRestaurant.getName()
        );



        // US1.3 Available Menu Items


        System.out.println("\n--- US1.3 Available Menu Items ---");

        List<Menu> availableMenu =
                menuService.getAvailableMenuItems();

        if (availableMenu.isEmpty()) {
            System.out.println("No available items.");
            scanner.close();
            return;
        }

        number = 1;

        // First: display ALL menu items
        for (Menu item : availableMenu) {

            System.out.printf(
                    "%d. %s | Price: $%.2f%n",
                    number,
                    item.getName(),
                    item.getPrice()
            );

            number++;
        }



        // Choose Menu Item


        System.out.print("Choose item: ");
        int itemChoice = scanner.nextInt();

        Menu selectedItem =
                availableMenu.get(itemChoice - 1);

        System.out.println(
                "You selected: " + selectedItem.getName()
        );



        // Enter Quantity


        System.out.print(
                "Enter quantity for "
                        + selectedItem.getName()
                        + ": "
        );

        int quantity = scanner.nextInt();



        // Sprint 2 - Create Order


        OrderItem orderItem =
                new OrderItem(selectedItem, quantity);

        Order order =
                new Order(
                        email,
                        selectedRestaurant,
                        "Jabal Al-Shamali"
                );

        order.additems(orderItem);



        // Delivery Address


        scanner.nextLine();

        System.out.print("Enter delivery address: ");
        String deliveryAddress = scanner.nextLine();


        // =========================
        // Sprint 2 - Check Order
        // =========================

        OrderService orderService =
                new OrderService(
                        order,
                        selectedRestaurant,
                        deliveryAddress
                );

        try {

            orderService.checkOrder();

            System.out.println("\nOrder is valid!");

            System.out.println(
                    "Item: " + selectedItem.getName()
            );

            System.out.println(
                    "Quantity: " + quantity
            );

            System.out.println(
                    "Total: $" + order.calculateTotal()
            );

            System.out.println(
                    "Status: " + order.getStatus()
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "\nOrder rejected: "
                            + e.getMessage()
            );

        }


        // =========================
        // Sprint 2 - Cancel Order
        // =========================

        System.out.print(
                "\nDo you want to cancel the order? (yes/no): "
        );

        String cancel = scanner.nextLine();

        if (cancel.equalsIgnoreCase("yes")) {

            try {

                orderService.cancelOrder();

                System.out.println(
                        "Order cancelled successfully."
                );

                System.out.println(
                        "Status: " + order.getStatus()
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Cannot cancel order: "
                                + e.getMessage()
                );
            }
        }

        scanner.close();
    }
}