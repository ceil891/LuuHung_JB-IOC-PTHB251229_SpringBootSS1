package com.example.productmanagement.controller;

import com.example.productmanagement.model.Product;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") git init
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1. Lấy danh sách (GET)
    @GetMapping
    public List<Product> listProducts() {
        return productService.getAllProducts();
    }

    // 2. Thêm mới (POST) - Sử dụng @RequestBody để nhận JSON
    @PostMapping
    public String addProduct(@RequestBody Product product) {
        productService.addProduct(product);
        return "Thêm sản phẩm thành công!";
    }

    // 3. Cập nhật (PUT) - Sử dụng @PathVariable để lấy ID từ URL
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product product) {
        productService.updateProduct(id, product);
        return "Cập nhật sản phẩm có ID " + id + " thành công!";
    }

    // 4. Xóa (DELETE)
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return "Xóa sản phẩm có ID " + id + " thành công!";
    }
}