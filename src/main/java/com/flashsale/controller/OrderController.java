package com.flashsale.controller;

import com.flashsale.model.Order;
import com.flashsale.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    // This URL matches the <form> action in buy-form.html
    @PostMapping("/order/place")
    public String placeNewOrder(
            @ModelAttribute Order order,
            @RequestParam("fspId") int fspId
    ) {
        // We'll hardcode the user ID to 2 (the "customer" user)
        // In a real app, this would come from Spring Security
        int userId = 2; 

        try {
            Order newOrder = orderService.placeOrder(order, fspId, userId);
            // Redirect to the confirmation page on success
            return "redirect:/order/confirmation/" + newOrder.getOrderId();
        } catch (Exception e) {
            // If it fails (e.g., out of stock), redirect back with an error
            // (We'll build this error handling later)
            return "redirect:/buy/" + fspId + "?error=StockError";
        }
    }
}