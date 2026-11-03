package org.example;

import domain.*;
import observer.CustomerNotificationService;
import payment.PaymentResult;
import payment.PaymentService;
import pricing.*;
import repository.DriverRepository;
import repository.MenuRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import service.*;
import strategy.*;

import java.time.LocalDateTime;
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
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter delivery address: ");
        String deliveryAddress = scanner.nextLine();

        // =========================
        // Sprint 5 - Order Types Choice (Polymorphism)
        // =========================
        System.out.println("\n--- Select Order Type (Sprint 5) ---");
        System.out.println("1. Standard Order");
        System.out.println("2. Express Order (Extra Fee)");
        System.out.println("3. Scheduled Order (Future Delivery)");
        System.out.print("Choice: ");
        int orderTypeChoice = scanner.nextInt();
        scanner.nextLine();

        Order order;
        switch (orderTypeChoice) {
            case 2:
                System.out.print("Enter Express Priority Fee ($): ");
                double expressFee = scanner.nextDouble();
                scanner.nextLine();
                order = new ExpressOrder(email, selectedRestaurant, deliveryAddress, expressFee);
                break;
            case 3:
                System.out.print("Enter hours from now for delivery: ");
                int hours = scanner.nextInt();
                scanner.nextLine();
                order = new ScheduledOrder(email, selectedRestaurant, deliveryAddress, LocalDateTime.now().plusHours(hours));
                break;
            case 1:
            default:
                order = new StandardOrder(email, selectedRestaurant, deliveryAddress);
                break;
        }

        OrderItem orderItem = new OrderItem(selectedItem, quantity);
        order.additems(orderItem);

        // =========================
        // Sprint 4 & 5 - Pricing & Distance
        // =========================

        System.out.print("\nEnter delivery distance (km): ");
        double distance = scanner.nextDouble();
        scanner.nextLine();

        DeliveryCostService deliveryCostService = new DeliveryCostService(distance);
        double baseDeliveryFee = deliveryCostService.calculateCost();
        double foodTotal = orderItem.getTotal();

        // Apply peak-hour pricing automatically
        PeakHourPricing peakPricing = new PeakHourPricing(new RealTimeService());
        double peakDeliveryFee = peakPricing.applyPricing(foodTotal + baseDeliveryFee, baseDeliveryFee);

        System.out.println("\n--- Delivery Pricing Options ---");
        System.out.println("1. Normal");
        System.out.println("2. Express Pricing");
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
                finalTotal = normalPricing.applyPricing(foodTotal + finalDeliveryFee, finalDeliveryFee);
                break;
            }
            case 2: {
                PricingStrategy expressPricing = new ExpressDeliveryPricing();
                finalDeliveryFee = expressPricing.applyPricing(foodTotal + peakDeliveryFee, peakDeliveryFee);
                finalTotal = foodTotal + finalDeliveryFee;
                break;
            }
            case 3: {
                PricingStrategy promotionalPricing = new PromotionalPricing();
                finalDeliveryFee = peakDeliveryFee;
                finalTotal = promotionalPricing.applyPricing(foodTotal + finalDeliveryFee, finalDeliveryFee);

                if (foodTotal > 100.0) {
                    System.out.println("Congratulations! You received a discount.");
                } else {
                    System.out.println("Your food total does not qualify for the discount.");
                }
                break;
            }
            default:
                System.out.println("Invalid pricing option.");
                scanner.close();
                return;
        }

        // Add Sprint 5 Express Fee if applicable
        if (order instanceof ExpressOrder) {
            finalDeliveryFee += ((ExpressOrder) order).getExpressFee();
            finalTotal += ((ExpressOrder) order).getExpressFee();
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
            System.out.println("Order Type: " + order.getClass().getSimpleName());
            System.out.println("Item: " + selectedItem.getName());
            System.out.println("Quantity: " + quantity);
            System.out.println("Food Total: $" + orderItem.getTotal());
            System.out.println("Delivery Distance: " + distance + " km");
            System.out.println("Delivery Fee: $" + order.getDeliveryFee());
            System.out.println("Final Total: $" + finalTotal);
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
                    isOrderValid = false;
                } catch (IllegalArgumentException e) {
                    System.out.println("Cannot cancel order: " + e.getMessage());
                }
            }
        }

        // =========================
        // Cash Payment
        // =========================
        boolean paymentSuccessful = false;

        if (isOrderValid && order.getStatus() != OrderStatus.CANCELLED) {
            System.out.printf("%nAmount to pay: $%.2f%n", finalTotal);
            System.out.print("Enter cash amount: $");
            double amountPaid = scanner.nextDouble();
            scanner.nextLine();

            PaymentService paymentService = new PaymentService();
            PaymentResult paymentResult = paymentService.processPayment(order, finalTotal, amountPaid);

            if (paymentResult.getSuccess()) {
                paymentSuccessful = true;
                System.out.println("Payment successful!");
                System.out.printf("Change: $%.2f%n", paymentResult.getChange());
            } else {
                System.out.println("Payment failed!");
            }

            System.out.println("Payment Status: " + order.getpaymentStatus());
        }

        // =========================
        // Sprint 5 - Driver Assignment & Strategy Policy Check
        // =========================
        if (isOrderValid && paymentSuccessful && order.getStatus() != OrderStatus.CANCELLED) {
            System.out.println("\n--- Driver Assignment & Order Tracking ---");

            CustomerNotificationService notificationService = new CustomerNotificationService(order.getCustomerEmail());
            order.addObserver(notificationService);

            DriverRepository driverRepository = new DriverRepository();
            DeliveryAssignmentService assignmentService = new DeliveryAssignmentService(driverRepository);

            DriverSelectionStrategy selectionStrategy;
            if (order.calculateTotal() > 50.0) {
                selectionStrategy = new FastestDriverStrategy();
            } else {
                selectionStrategy = new NearestDriverStrategy();
            }

            boolean driverAssigned = assignmentService.assignDriver(order, selectionStrategy);

            if (driverAssigned) {
                Driver assignedDriver = order.getAssignedDriver();
                System.out.println("Assigned Driver: " + assignedDriver.getName() + " (" + assignedDriver.getClass().getSimpleName() + ")");

                // Sprint 5 Policy check verification using Dynamic Strategy Selection
                DriverPolicyStrategy policyStrategy;
                if (assignedDriver instanceof BicycleDriver) {
                    policyStrategy = new BicyclePolicyStrategy();
                } else if (assignedDriver instanceof ElectricVehicleDriver) {
                    policyStrategy = new ElectricVehiclePolicyStrategy();
                } else {
                    policyStrategy = (d, dist) -> d.isAvailable();
                }

                boolean canDeliver = policyStrategy.canDeliver(assignedDriver, distance);

                if (canDeliver) {
                    System.out.println("Driver Policy Verification: PASSED");

                    System.out.println("\n--- Order Updates ---");
                    order.setStatus(OrderStatus.OUT_FOR_DELIVERY);
                    order.setStatus(OrderStatus.DELIVERED);
                } else {
                    System.out.println("Driver Policy Verification: FAILED");

                    // إرسال إشعار فشل التعيين تلقائياً (Observer Pattern)
                    notificationService.update("Delivery assignment failed: Selected driver ("
                            + assignedDriver.getName() + ") cannot cover " + distance + " km with current policy limits.");

                    System.out.println("[Notice] Selected driver cannot cover this delivery distance (" + distance + " km) with their current vehicle limits.");

                    System.out.print("\nDo you want to re-assign a Car Driver or Cancel Order? (1: Re-assign Car Driver, 2: Cancel Order): ");
                    int choice = scanner.nextInt();

                    if (choice == 1) {
                        Driver carDriver = new CarDriver("Tariq (Car Driver)", null, "Available", 1.0, 5.0);
                        order.assignDriver(carDriver);
                        System.out.println("New Assigned Driver: " + carDriver.getName() + " (CarDriver)");
                        System.out.println("Driver Policy Verification: PASSED");

                        System.out.println("\n--- Order Updates ---");
                        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);
                        order.setStatus(OrderStatus.DELIVERED);
                    } else {
                        order.setStatus(OrderStatus.CANCELLED);
                        System.out.println("\nOrder has been CANCELLED. Refund of $" + finalTotal + " processed.");
                    }
                }
            }
        }

        scanner.close();
    }
}