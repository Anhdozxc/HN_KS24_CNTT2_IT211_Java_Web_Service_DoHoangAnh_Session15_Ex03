package com.example.bai3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

// Controller xử lý các request liên quan đến sản phẩm
@RestController
public class ProductController {
    
    // Endpoint trả về danh sách sản phẩm - yêu cầu đăng nhập
    @GetMapping("/products")
    public List<String> getAllProducts() {
        // Trả về danh sách sản phẩm mẫu
        return Arrays.asList("Laptop Thinkpad", "Mouse Logitech", "Keyboard Akko");
    }
    
    // Endpoint trang chủ - không yêu cầu đăng nhập (public)
    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub!";
    }
}
