package com.ecommerce.store.controller;

import com.ecommerce.store.model.User;
import com.ecommerce.store.service.OrderService;
import com.ecommerce.store.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final UserService userService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    private User getCurrentUser(Authentication auth) {
        return userService.findByEmail(auth.getName());
    }

    @PostMapping("/checkout")
    public String checkout(Authentication auth) {
        User user = getCurrentUser(auth);
        orderService.createOrderFromCart(user);
        return "redirect:/orders?success=true";
    }

    @GetMapping
    public String orderHistory(Authentication auth, Model model,
            @RequestParam(value = "success", required = false) String success) {
        User user = getCurrentUser(auth);
        model.addAttribute("orders", orderService.getUserOrders(user));
        if (success != null) {
            model.addAttribute("success", "Order placed successfully!");
        }
        return "orders";
    }
}
