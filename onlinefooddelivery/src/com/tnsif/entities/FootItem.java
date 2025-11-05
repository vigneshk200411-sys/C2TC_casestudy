package com.tnsif.onlineFoodDeliveryApplication.entities;

public class FootItem {
	 private int id;
	    private String name;
	    private double price;

	    public FootItem(int id, String name, double price) {
	        this.id = id;
	        this.name = name;
	        this.price = price;
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public double getPrice() { return price; }

	    public void setName(String name) { this.name = name; }
	    public void setPrice(double price) { this.price = price; }

	    @Override
	    public String toString() {
	        return "FoodItem{id=" + id + ", name='" + name + "', price=Rs." + price + "}";
	    }
	}
