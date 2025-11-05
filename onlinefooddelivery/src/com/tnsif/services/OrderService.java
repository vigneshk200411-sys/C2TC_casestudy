package com.tnsif.onlineFoodDeliveryApplication.services;
import java.util.*;
import com.tnsif.onlineFoodDeliveryApplication.entities.*;
public class OrderService {


    // Store all orders and delivery persons in memory
	private List<Order> orders = new ArrayList<>();
    private List<DeliveryPerson> deliveryPersons = new ArrayList<>();

    // ---------- PLACE ORDER ----------
    public void placeOrder(Customer customer) {
        if (customer == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        if (customer.getCart().getItems().isEmpty()) {
            System.out.println("❌ Cart is empty! Cannot place order.");
            return;
        }

        // Create a new order using OOP association between Customer and Order
        Order newOrder = new Order(orders.size() + 1, customer);
        orders.add(newOrder);
        System.out.println("✅ Order placed successfully! Order ID: " + newOrder.getOrderId());
    }

    // ---------- VIEW ORDERS BY CUSTOMER ----------
    public void viewOrdersByCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        boolean found = false;
        for (Order order : orders) {
            if (order.getCustomer().getUserId() == customer.getUserId()) {
                System.out.println(order);
                found = true;
            }
        }

        if (!found)
            System.out.println("No orders found for this customer.");
    }

    // ---------- VIEW ALL ORDERS (for Admin) ----------
    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders available right now.");
        } else {
            System.out.println("\n--- All Orders ---");
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }

    // ---------- ADD DELIVERY PERSON ----------
    public void addDeliveryPerson(int id, String name, long contactNo) {
        DeliveryPerson dp = new DeliveryPerson(id, name, contactNo);
        deliveryPersons.add(dp);
        System.out.println("✅ Delivery person added successfully!");
    }

    // ---------- ASSIGN DELIVERY PERSON TO ORDER ----------
    public void assignDeliveryPerson(int orderId, int deliveryPersonId) {
        Order order = null;
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                order = o;
                break;
            }
        }

        DeliveryPerson person = null;
        for (DeliveryPerson d : deliveryPersons) {
            if (d.getDeliveryPersonId() == deliveryPersonId) {
                person = d;
                break;
            }
        }

        if (order != null && person != null) {
            order.setDeliveryPerson(person);
            order.setStatus("Assigned");
            System.out.println("✅ Delivery person assigned to Order ID: " + orderId);
        } else {
            System.out.println("❌ Invalid Order ID or Delivery Person ID!");
        }
    }

    // ---------- GETTERS ----------
    public List<Order> getOrders() {
        return orders;
    }

    public List<DeliveryPerson> getDeliveryPersons() {
        return deliveryPersons;
    }
}