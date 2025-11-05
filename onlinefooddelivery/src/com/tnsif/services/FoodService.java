package com.tnsif.onlineFoodDeliveryApplication.services;

import com.tnsif.onlineFoodDeliveryApplication.entities.*;
import java.util.*;
public class FoodService {
	private List<Restaurant> restaurants = new ArrayList<>();

    // Add new restaurant
    public void addRestaurant(int id, String name) {
        restaurants.add(new Restaurant(id, name));
        System.out.println("✅ Restaurant added successfully!");
    }

    // Add new food item to a restaurant
    public void addFoodItemToRestaurant(int restaurantId, FootItem item) {
        for (Restaurant r : restaurants) {
            if (r.getId() == restaurantId) {
                r.addFoodItem(item);
                System.out.println("✅ Food item added to restaurant!");
                return;
            }
        }
        System.out.println("❌ Restaurant not found!");
    }

    // Remove a food item
    public void removeFoodItemFromRestaurant(int restaurantId, int foodId) {
        for (Restaurant r : restaurants) {
            if (r.getId() == restaurantId) {
                r.removeFoodItem(foodId);
                System.out.println("✅ Food item removed successfully!");
                return;
            }
        }
        System.out.println("❌ Restaurant not found!");
    }

    // Display restaurants and their menus
    public void viewRestaurantsAndMenu() {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        for (Restaurant r : restaurants) {
            System.out.println(r);
            for (FootItem f : r.getMenu()) {
                System.out.println("  - " + f);
            }
        }
    }

    // Add food to customer's cart
    public void addFoodToCart(Customer customer, int restaurantId, int foodId, int quantity) {
        for (Restaurant r : restaurants) {
            if (r.getId() == restaurantId) {
                for (FootItem f : r.getMenu()) {
                    if (f.getId() == foodId) {
                        customer.getCart().addItem(f, quantity);
                        System.out.println("✅ Food added to cart!");
                        return;
                    }
                }
            }
        }
        System.out.println("❌ Food item not found!");
    }

    public List<Restaurant> getRestaurants() {
        return restaurants;
    }
}
