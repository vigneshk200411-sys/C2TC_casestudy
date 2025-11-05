package com.tnsif.onlineFoodDeliveryApplication.services;

import com.tnsif.onlineFoodDeliveryApplication.entities.*;
import java.util.*;
public class CustomerService {
	private List<Customer> customers = new ArrayList<>();

    // Add new customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("✅ Customer added successfully!");
    }

    // Get customer by ID
    public Customer getCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getUserId() == id)
                return c;
        }
        System.out.println("❌ Customer not found!");
        return null;
    }

    // View all customers (optional)
    public void viewAllCustomers() {
        if (customers.isEmpty())
            System.out.println("No customers registered yet.");
        else
            customers.forEach(System.out::println);
    }
}