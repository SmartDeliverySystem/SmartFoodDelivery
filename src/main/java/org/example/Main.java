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
import service.RestaurantService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static  void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number=1;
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
            } else
            {
               // int number=1;
                for (Restaurant r : openRestaurants) {
                    System.out.println(number+"." + r.getName());
                    number++;
                }
            }
int num= scanner.nextInt();
           switch (num)
           {
               case 1:
                   System.out.println("\n--- US1.3 Available Menu Items ---");
                   List<Menu> availableMenu = menuService.getAvailableMenuItems();
                   if (availableMenu.isEmpty()) {
                       System.out.println("No available items.");
                   } else
                   {
                       number=1;
                       for (Menu item : availableMenu)
                       {

                           System.out.printf(number+". %s | Price: $%.2f%n", item.getName(), item.getPrice());
                               number++;
                          /** int num2= scanner.nextInt();
                           switch(num2)
                           {
                               case 1:
                                   System.out.print("Quantity"+item.getName()+":");
                                   int quantity=scanner.nextInt();
                                   OrderItem orderitem=new OrderItem(item,quantity);
                                   double tot=orderitem.getTotal();
                                   System.out.println(item.getName()+"*"+quantity);
                                   System.out.println("total:"+tot);

                           }**/
                       }
for(Menu item : availableMenu)
{
     int num2= scanner.nextInt();
     switch(num2)
     {
     case 1:
     System.out.print("Quantity"+item.getName()+":");
     int quantity=scanner.nextInt();
     OrderItem orderitem=new OrderItem(item,quantity);
     double tot=orderitem.getTotal();
     System.out.println(item.getName()+"*"+quantity);
     System.out.println("total:"+tot);

     }
}
                   }
                   break;



           }

          /**  System.out.println("\n--- US1.3 Available Menu Items ---");
            List<Menu> availableMenu = menuService.getAvailableMenuItems();
            if (availableMenu.isEmpty()) {
                System.out.println("No available items.");
            } else
            {
                for (Menu item : availableMenu)
                {
                    System.out.printf("- %s | Price: $%.2f%n", item.getName(), item.getPrice());
                }
            }

        } else {
            System.out.println("Error: Invalid credentials!");
        }**/
        }
        scanner.close();
    }
}