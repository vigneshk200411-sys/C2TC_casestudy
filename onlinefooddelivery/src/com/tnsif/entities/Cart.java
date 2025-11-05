package com.tnsif.onlineFoodDeliveryApplication.entities;
import java.util.*;
import java.util.Map.Entry;

public class Cart {
	private Map<FootItem, Integer> items = new HashMap<>();

    public void addItem(FootItem foodItem, int quantity) {
        items.put(foodItem, items.getOrDefault(foodItem, 0) + quantity);
    }

    public void removeItem(FootItem foodItem) {
        items.remove(foodItem);
    }

    public Map<FootItem, Integer> getItems() {
        return items;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Cart:\n");
        double total = 0;
        for (Entry<FootItem, Integer> entry : items.entrySet()) {
            double cost = entry.getKey().getPrice() * entry.getValue();
            total += cost;
            sb.append("Food: ").append(entry.getKey().getName())
              .append(", Qty: ").append(entry.getValue())
              .append(", Cost: Rs. ").append(cost).append("\n");
        }
        sb.append("Total Cost: Rs. ").append(total);
        return sb.toString();
    }
}
