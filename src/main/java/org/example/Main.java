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
import payment.PaymentService;
import payment.PaymentResult;
import payment.PaymentStatus;
import service.DeliveryCostService;
import pricing.PricingStrategy;
import pricing.NormalPricing;
import pricing.PromotionalPricing;
import pricing.ExpressDeliveryPricing;
import pricing.PeakHourPricing;
import service.RealTimeService;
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

      /**  System.out.print("Enter delivery distance (km): ");
        double distance = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        DeliveryCostService deliveryCostService = new DeliveryCostService(distance);
        double deliveryFee = deliveryCostService.calculateCost();
        order.setDeliveryFee(deliveryFee);**/


        // =========================
        // Sprint 4 - Pricing
        // =========================

        System.out.print("Enter delivery distance (km): ");
        double distance = scanner.nextDouble();
        scanner.nextLine();

        DeliveryCostService deliveryCostService =
                new DeliveryCostService(distance);

        double baseDeliveryFee = deliveryCostService.calculateCost();
        double foodTotal = orderItem.getTotal();

        // Apply peak-hour pricing automatically
        PeakHourPricing peakPricing =
                new PeakHourPricing(new RealTimeService());

        double peakDeliveryFee = peakPricing.applyPricing(
                foodTotal + baseDeliveryFee,
                baseDeliveryFee
        );

        System.out.println("\n--- Delivery Options ---");
        System.out.println("1. Normal");
        System.out.println("2. Express");
        System.out.println("3. Promotional");

        System.out.print("Choose pricing option: ");
        int pricingChoice = scanner.nextInt();
        scanner.nextLine();

        double finalDeliveryFee;
        double finalTotal;


        switch (pricingChoice) {
            case 1: {
                finalDeliveryFee = peakDeliveryFee;

                PricingStrategy normalPricing = new NormalPricing();
                finalTotal = normalPricing.applyPricing(
                        foodTotal + finalDeliveryFee,
                        finalDeliveryFee
                );
                break;
            }

            case 2: {
                PricingStrategy expressPricing =
                        new ExpressDeliveryPricing();

                finalDeliveryFee = expressPricing.applyPricing(foodTotal + peakDeliveryFee, peakDeliveryFee);

                finalTotal = foodTotal + finalDeliveryFee;
                break;
            }


            case 3: {
                PricingStrategy promotionalPricing =
                        new PromotionalPricing();

                finalDeliveryFee = peakDeliveryFee;

                finalTotal = promotionalPricing.applyPricing(
                        foodTotal + finalDeliveryFee,
                        finalDeliveryFee
                );

                if (foodTotal > 100.0) {
                    System.out.println("Congratulations! You received a 40% discount.");
                } else {
                    System.out.println(
                            "Your food total does not qualify for the discount."
                    );
                }

                break;
            }


            default:
                System.out.println("Invalid pricing option.");
                scanner.close();
                return;
        }

        // Save the final delivery fee in the order
        order.setDeliveryFee(finalDeliveryFee);

        System.out.printf("%nFood Total: $%.2f%n", foodTotal);
        System.out.printf("Delivery Fee: $%.2f%n", finalDeliveryFee);
        System.out.printf("Final Total: $%.2f%n", finalTotal);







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
            System.out.println("Food Total: $" + orderItem.getTotal());
            System.out.println("Delivery Distance: " + distance + " km");
            System.out.println("Delivery Fee: $" + order.getDeliveryFee());
            System.out.println("Final Total: $" +  finalTotal);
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
        // Sprint 4 - Cash Payment
        // =========================
       /** boolean paymentSuccessful = false;

        if (isOrderValid && order.getStatus() != domain.OrderStatus.CANCELLED) {

            System.out.println("\n--- Cash Payment ---");

            // Display the amount that the customer needs to pay
            double total = order.calculateTotal();
            System.out.printf("Total amount: $%.2f%n", total);

            // Read the amount paid by the customer
            System.out.print("Enter cash amount: $");
            double amountPaid = scanner.nextDouble();

            // Process the payment
            PaymentService paymentService = new PaymentService();
            PaymentResult paymentResult =
                    paymentService.processPayment(order, amountPaid);

            if (paymentResult.getSuccess()) {
                paymentSuccessful = true;

                System.out.println("Payment successful!");
                System.out.printf(
                        "Change: $%.2f%n",
                        paymentResult.getChange()
                );
            } else {
                System.out.println("Payment failed! Insufficient or invalid amount.");
            }

            System.out.println("Payment Status: " + order.getpaymentStatus());
        }**/






        // =========================
        // Sprint 4 - Cash Payment
        // =========================

        boolean paymentSuccessful = false;

        if (isOrderValid
                && order.getStatus() != domain.OrderStatus.CANCELLED) {

            System.out.printf(
                    "%nAmount to pay: $%.2f%n",
                    finalTotal
            );

            System.out.print("Enter cash amount: $");
            double amountPaid = scanner.nextDouble();
            scanner.nextLine();

            PaymentService paymentService = new PaymentService();

            PaymentResult paymentResult =
                    paymentService.processPayment(
                            order,
                            finalTotal,
                            amountPaid
                    );

            if (paymentResult.getSuccess()) {
                paymentSuccessful = true;
                System.out.println("Payment successful!");
                System.out.printf(
                        "Change: $%.2f%n",
                        paymentResult.getChange()
                );
            } else {
                System.out.println("Payment failed!");
            }

            System.out.println(
                    "Payment Status: " + order.getpaymentStatus()
            );
        }







        // =========================
        // Driver Assignment & Real-time Notifications
        // =========================
        if (isOrderValid && paymentSuccessful && order.getStatus() != domain.OrderStatus.CANCELLED) {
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