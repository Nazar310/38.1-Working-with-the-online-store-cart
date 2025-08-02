package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> items = new ArrayList<>();

    public void add(Product product) {
        items.add(product);
    }

    public void remove(int id) {
        items.removeIf(p -> p.getId() == id);
    }

    public List<Product> getItems() {
        return items;
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Кошик порожній.");
        } else {
            System.out.println("Товари в кошику:");
            items.forEach(System.out::println);
        }
    }
}
