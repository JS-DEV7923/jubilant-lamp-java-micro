package com.ecommerce.product.service;

import com.ecommerce.product.model.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    private final Map<Long, Product> products = new HashMap<>();

    private Long nextId = 1L;

    public ProductService() {
        products.put(1L, new Product(1L, "MacBook", 120000));
        products.put(2L, new Product(2L, "iPhone", 80000));
        products.put(3L, new Product(3L, "Keyboard", 3000));

        nextId = 4L;
    }

    public List<Product> getAllProducts() {
        return List.copyOf(products.values());
    }

    public Product getProductById(Long id) {
        return products.get(id);
    }

    public Product createProduct(String name, double price) {

        Product product = new Product(nextId, name, price);

        products.put(nextId, product);

        nextId++;

        return product;
    }

    public Product updateProduct(Long id, String name, double price) {

        if (!products.containsKey(id)) {
            return null;
        }

        Product updatedProduct = new Product(id, name, price);

        products.put(id, updatedProduct);

        return updatedProduct;
    }

    public boolean deleteProduct(Long id) {
        return products.remove(id) != null;
    }
}