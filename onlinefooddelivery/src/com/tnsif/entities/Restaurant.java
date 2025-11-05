package com.tnsif.onlineFoodDeliveryApplication.entities;
import java.util.*;

public class Restaurant {
	private int id;
    private String name;
    private List<FootItem> menu = new ArrayList<>();

    public Restaurant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<FootItem> getMenu() { return menu; }

    public void addFoodItem(FootItem item) {
        menu.add(item);
    }

    public void removeFoodItem(int itemId) {
        menu.removeIf(f -> f.getId() == itemId);
    }

    @Override
    public String toString() {
        return "Restaurant ID: " + id + ", Name: " + name;
    }
}
