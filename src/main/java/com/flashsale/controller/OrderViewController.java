package com.flashsale.controller;

import com.flashsale.model.FlashSaleProduct;
import com.flashsale.model.Order;
import com.flashsale.service.FlashSaleService;
import com.flashsale.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class OrderViewController {

    @Autowired
    private FlashSaleService flashSaleService;
    @Autowired
    private OrderService orderService;

    // Serves the checkout page
    @GetMapping("/buy/{fspId}")
    public String getBuyFormPage(@PathVariable int fspId, Model model) {
        FlashSaleProduct fsp = flashSaleService.getFlashSaleProductById(fspId);

        model.addAttribute("fsp", fsp);
        model.addAttribute("order", new Order()); // Add an empty order object for the form

        return "buy-form";
    }

    // Serves the confirmation page
    @GetMapping("/order/confirmation/{orderId}")
    public String getOrderConfirmationPage(@PathVariable int orderId, Model model) {
        Order order = orderService.getOrderById(orderId);
        model.addAttribute("order", order);
        return "order-confirmation";
    }

    // Serves the history page
    @GetMapping("/history")
    public String getHistoryPage(Model model) {
        // We'll hardcode user 2 ("customer") for this demo
        int userId = 2;
        List<Order> orders = orderService.getOrderHistory(userId);
        model.addAttribute("orders", orders);
        return "history";
    }
}
