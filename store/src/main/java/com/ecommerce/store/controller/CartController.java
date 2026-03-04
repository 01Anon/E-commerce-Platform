package com.ecommerce.store.controller;

import com.ecommerce.store.model.User;
import com.ecommerce.store.service.CartService;
import com.ecommerce.store.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final UserService userService;

    public CartController(CartService cartService, UserService userService) {
        this.cartService = cartService;
        this.userService = userService;
    }

    private User getCurrentUser(Authentication auth) {
        return userService.findByEmail(auth.getName());
    }

    @GetMapping
    public String viewCart(Authentication auth, Model model) {
        User user = getCurrentUser(auth);
        model.addAttribute("cartItems", cartService.getCartItems(user));
        model.addAttribute("total", cartService.getTotal(user));
        return "cart";
    }

    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable("productId") Long productId, Authentication auth) {
        cartService.addToCart(getCurrentUser(auth), productId);
        return "redirect:/products";
    }

    @PostMapping("/update/{cartItemId}")
    public String updateQuantity(@PathVariable("cartItemId") Long cartItemId,
            @RequestParam(value = "quantity") int quantity) {
        cartService.updateQuantity(cartItemId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{cartItemId}")
    public String removeFromCart(@PathVariable("cartItemId") Long cartItemId) {
        cartService.removeFromCart(cartItemId);
        return "redirect:/cart";
    }
}
