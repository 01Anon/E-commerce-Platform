package com.ecommerce.store.controller;

import com.ecommerce.store.model.Product;
import com.ecommerce.store.service.OrderService;
import com.ecommerce.store.service.ProductService;
import com.ecommerce.store.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ProductService productService;
    private final UserService userService;
    private final OrderService orderService;

    public AdminController(ProductService productService, UserService userService, OrderService orderService) {
        this.productService = productService;
        this.userService = userService;
        this.orderService = orderService;
    }

    // ===== Dashboard =====
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("totalOrders", orderService.countOrders());
        model.addAttribute("totalRevenue", orderService.getTotalRevenue());
        model.addAttribute("totalProducts", productService.getAllProducts().size());
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("newProduct", new Product());
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin";
    }

    // ===== Product Management =====
    @PostMapping("/products/add")
    public String addProduct(@ModelAttribute Product product) {
        productService.save(product);
        return "redirect:/admin#products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.delete(id);
        return "redirect:/admin#products";
    }

    // ===== User Management =====
    @PostMapping("/users/{id}/role")
    public String changeUserRole(@PathVariable("id") Long id, @RequestParam(value = "role") String role) {
        userService.changeRole(id, role);
        return "redirect:/admin#users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/admin#users";
    }

    // ===== Order Management =====
    @PostMapping("/orders/{id}/status")
    public String changeOrderStatus(@PathVariable("id") Long id, @RequestParam(value = "status") String status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/admin#orders";
    }
}
