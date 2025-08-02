package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(new Product(1, "Кава", 60.0));
        products.add(new Product(2, "Чай", 40.0));
        products.add(new Product(3, "Печиво", 25.0));
    }

    public List<Product> getAll() {
        return products;
    }

    public Product getById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public void add(Product product) {
        products.add(product);
    }

    public void update(Product updated) {
        Product p = getById(updated.getId());
        if (p != null) {
            p.setName(updated.getName());
            p.setPrice(updated.getPrice());
        }
    }

    public void delete(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}
