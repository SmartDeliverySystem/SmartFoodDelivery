package org.example;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import repository.DriverRepository;
import repository.MenuRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import service.AuthService;
import service.DeliveryAssignmentService;
import service.MenuService;
import service.OrderService;
import service.RestaurantService;
import observer.CustomerNotificationService;
import strategy.NearestDriverStrategy;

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
        RestaurantService restaurantService = new RestaurantService(restaurantRepository);
        MenuService menuService = new MenuService(menuRepository);

        System.out.println("=== Smart Food Delivery System ===");

        // =========================
        // User Authentication
        // =========================
        System.out.println("\n--- User Login ---");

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

        // =========================
        // Available Restaurants
        // =========================
        System.out.println("--- Available Open Restaurants ---");

        List<Restaurant> openRestaurants = restaurantService.getOpenRestaurants();

        if (openRestaurants.isEmpty()) {
            System.out.println("No open restaurants available.");
            scanner.close();
            return;
        }

        int number = 1;
        for (Restaurant restaurant : openRestaurants) {
            System.out.println(number + ". " + restaurant.getName());
            number++;
        }

        System.out.print("Choose restaurant: ");
        int restaurantChoice = scanner.nextInt();

        // Get selected restaurant
        Restaurant selectedRestaurant = openRestaurants.get(restaurantChoice - 1);
        System.out.println("\nYou selected: " + selectedRestaurant.getName());

        // =========================
        // Available Menu Items
        // =========================
        System.out.println("\n--- Available Menu Items ---");

        List<Menu> availableMenu = menuService.getAvailableMenuItems();

        if (availableMenu.isEmpty()) {
            System.out.println("No available items.");
            scanner.close();
            return;
        }

        number = 1;
        for (Menu item : availableMenu) {
            System.out.printf("%d. %s | Price: $%.2f%n", number, item.getName(), item.getPrice());
            number++;
        }

        // Choose Menu Item
        System.out.print("Choose item: ");
        int itemChoice = scanner.nextInt();

        Menu selectedItem = availableMenu.get(itemChoice - 1);
        System.out.println("You selected: " + selectedItem.getName());

        // Enter Quantity
        System.out.print("Enter quantity for " + selectedItem.getName() + ": ");
        int quantity = scanner.nextInt();

        // =========================
        // Create Order
        // =========================
        OrderItem orderItem = new OrderItem(selectedItem, quantity);
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter delivery address: ");
        String deliveryAddress = scanner.nextLine();

        Order order = new Order(email, selectedRestaurant, deliveryAddress);
        order.additems(orderItem);

        // =========================
        // Validate Order
        // =========================
        OrderService orderService = new OrderService(order, selectedRestaurant, deliveryAddress);
        boolean isOrderValid = false;

        try {
            orderService.checkOrder();
            isOrderValid = true;

            System.out.println("\nOrder is valid!");
            System.out.println("Item: " + selectedItem.getName());
            System.out.println("Quantity: " + quantity);
            System.out.println("Total: $" + order.calculateTotal());
            System.out.println("Status: " + order.getStatus());

        } catch (IllegalArgumentException e) {
            System.out.println("\nOrder rejected: " + e.getMessage());
        }

        // =========================
        // Cancel Order Option
        // =========================
        if (isOrderValid) {
            System.out.print("\nDo you want to cancel the order? (yes/no): ");
            String cancel = scanner.nextLine();

            if (cancel.equalsIgnoreCase("yes")) {
                try {
                    orderService.cancelOrder();
                    System.out.println("Order cancelled successfully.");
                    System.out.println("Status: " + order.getStatus());
                    isOrderValid = false; // تم إلغاء الطلب
                } catch (IllegalArgumentException e) {
                    System.out.println("Cannot cancel order: " + e.getMessage());
                }
            }
        }

        // =========================
        // Driver Assignment & Real-time Notifications
        // =========================
        if (isOrderValid && order.getStatus() != domain.OrderStatus.CANCELLED) {
            System.out.println("\n--- Driver Assignment & Order Tracking ---");

            // 1. تسجيل الزبون في نظام الإشعارات (Observer Pattern)
            CustomerNotificationService notificationService = new CustomerNotificationService(order.getCustomerEmail());
            order.addObserver(notificationService);

            // 2. تعيين السائق (النظام يحدد الاستراتيجية تلقائياً بناءً على معايير الطلب)
            DriverRepository driverRepository = new DriverRepository();
            DeliveryAssignmentService assignmentService = new DeliveryAssignmentService(driverRepository);

            // شرط النظام: إذا كان إجمالي الطلب أكثر من 50$ يختار أسرع سائق، وإلا يختار أقرب سائق
            strategy.DriverSelectionStrategy strategy;
            if (order.calculateTotal() > 50.0) {
                strategy = new strategy.FastestDriverStrategy();
            } else {
                strategy = new NearestDriverStrategy();
            }

            boolean driverAssigned = assignmentService.assignDriver(order, strategy);

            if (driverAssigned) {
                System.out.println("Assigned Driver Name: " + order.getAssignedDriver().getName());

                // 3. إرسال إشعارات تغيير حالة الطلب
                System.out.println("\n--- Order Updates ---");
                order.setStatus(domain.OrderStatus.OUT_FOR_DELIVERY);
                order.setStatus(domain.OrderStatus.DELIVERED);
            }
        }

        scanner.close();
    }
}