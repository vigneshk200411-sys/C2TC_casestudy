package com.tnsif.onlineFoodDeliveryApplication.application;
import java.util.*;
import com.tnsif.onlineFoodDeliveryApplication.services.*;
import com.tnsif.onlineFoodDeliveryApplication.entities.*;

public class MainApplication {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Create service objects
	        CustomerService customerService = new CustomerService();
	        FoodService foodService = new FoodService();
	        OrderService orderService = new OrderService();

	        while (true) {
	            System.out.println("\n==============================");
	            System.out.println("   ONLINE FOOD DELIVERY APP");
	            System.out.println("==============================");
	            System.out.println("1. Admin Menu");
	            System.out.println("2. Customer Menu");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");
	            int mainChoice = sc.nextInt();

	            switch (mainChoice) {
	                case 1 -> adminMenu(sc, foodService, orderService);
	                case 2 -> customerMenu(sc, customerService, foodService, orderService);
	                case 3 -> {
	                    System.out.println("Exiting system... Thank you!");
	                    System.exit(0);
	                }
	                default -> System.out.println("❌ Invalid choice! Try again.");
	            }
	        }
	    }

	    // ---------------- ADMIN MENU ----------------
	    private static void adminMenu(Scanner sc, FoodService foodService, OrderService orderService) {
	        while (true) {
	            System.out.println("\n--- ADMIN MENU ---");
	            System.out.println("1. Add Restaurant");
	            System.out.println("2. Add Food Item");
	            System.out.println("3. Remove Food Item");
	            System.out.println("4. View Restaurants & Menus");
	            System.out.println("5. View All Orders");
	            System.out.println("6. Add Delivery Person");
	            System.out.println("7. Assign Delivery Person");
	            System.out.println("8. Exit to Main Menu");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1 -> {
	                    System.out.print("Enter Restaurant ID: "); int rid = sc.nextInt();
	                    System.out.print("Enter Restaurant Name: "); String rname = sc.next();
	                    foodService.addRestaurant(rid, rname);
	                }
	                case 2 -> {
	                    System.out.print("Enter Restaurant ID: "); int rid = sc.nextInt();
	                    System.out.print("Enter Food ID: "); int fid = sc.nextInt();
	                    System.out.print("Enter Food Name: "); String fname = sc.next();
	                    System.out.print("Enter Price: "); double price = sc.nextDouble();
	                    foodService.addFoodItemToRestaurant(rid, new FootItem(fid, fname, price));
	                }
	                case 3 -> {
	                    System.out.print("Enter Restaurant ID: "); int rid = sc.nextInt();
	                    System.out.print("Enter Food ID: "); int fid = sc.nextInt();
	                    foodService.removeFoodItemFromRestaurant(rid, fid);
	                }
	                case 4 -> foodService.viewRestaurantsAndMenu();
	                case 5 -> orderService.viewAllOrders();
	                case 6 -> {
	                    System.out.print("Enter Delivery ID: "); int did = sc.nextInt();
	                    System.out.print("Enter Name: "); String dname = sc.next();
	                    System.out.print("Enter Contact No: "); long contact = sc.nextLong();
	                    orderService.addDeliveryPerson(did, dname, contact);
	                }
	                case 7 -> {
	                    System.out.print("Enter Order ID: "); int oid = sc.nextInt();
	                    System.out.print("Enter Delivery Person ID: "); int dpid = sc.nextInt();
	                    orderService.assignDeliveryPerson(oid, dpid);
	                }
	                case 8 -> { return; }
	                default -> System.out.println("❌ Invalid option! Try again.");
	            }
	        }
	    }

	    // ---------------- CUSTOMER MENU ----------------
	    private static void customerMenu(Scanner sc, CustomerService customerService,
	                                     FoodService foodService, OrderService orderService) {
	        while (true) {
	            System.out.println("\n--- CUSTOMER MENU ---");
	            System.out.println("1. Register Customer");
	            System.out.println("2. View Food Items");
	            System.out.println("3. Add Food to Cart");
	            System.out.println("4. View Cart");
	            System.out.println("5. Place Order");
	            System.out.println("6. View My Orders");
	            System.out.println("7. Exit to Main Menu");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1 -> {
	                    System.out.print("Enter User ID: "); int uid = sc.nextInt();
	                    System.out.print("Enter Name: "); String name = sc.next();
	                    System.out.print("Enter Contact No: "); long contact = sc.nextLong();
	                    customerService.addCustomer(new Customer(uid, name, contact));
	                }
	                case 2 -> foodService.viewRestaurantsAndMenu();
	                case 3 -> {
	                    System.out.print("Enter Customer ID: "); int cid = sc.nextInt();
	                    Customer cust = customerService.getCustomerById(cid);
	                    if (cust == null) break;
	                    System.out.print("Enter Restaurant ID: "); int rid = sc.nextInt();
	                    System.out.print("Enter Food ID: "); int fid = sc.nextInt();
	                    System.out.print("Enter Quantity: "); int qty = sc.nextInt();
	                    foodService.addFoodToCart(cust, rid, fid, qty);
	                }
	                case 4 -> {
	                    System.out.print("Enter Customer ID: "); int cid = sc.nextInt();
	                    Customer cust = customerService.getCustomerById(cid);
	                    if (cust != null)
	                        System.out.println(cust.getCart());
	                }
	                case 5 -> {
	                    System.out.print("Enter Customer ID: "); int cid = sc.nextInt();
	                    Customer cust = customerService.getCustomerById(cid);
	                    if (cust != null)
	                        orderService.placeOrder(cust);
	                }
	                case 6 -> {
	                    System.out.print("Enter Customer ID: "); int cid = sc.nextInt();
	                    Customer cust = customerService.getCustomerById(cid);
	                    if (cust != null)
	                        orderService.viewOrdersByCustomer(cust);
	                }
	                case 7 -> { return; }
	                default -> System.out.println("❌ Invalid option!");
	            }
	        }
	    }
	}

