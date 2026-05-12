package com.example.productmanagement.service;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1, "Laptop Dell", 1500));
        products.add(new Product(2, "iPhone 15", 1200));
        products.add(new Product(3, "Chuột Logitech", 25));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    // Thêm mới
    public void addProduct(Product product) {
        products.add(product);
    }

    // Cập nhật theo ID
    public void updateProduct(int id, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.set(i, updatedProduct);
                return;
            }
        }
    }

    // Xóa theo ID
    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}