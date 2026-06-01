package com.example.java_service_ss15_b1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String home() {
        return "Chào mừng đến với SmartRetailHub";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "Danh sách các sản phẩm công cộng";
    }

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "Danh sách yêu cầu (ADMIN only)";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "Trang hồ sơ người dùng";
    }
}