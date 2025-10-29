package com.flashsale.service;

import com.flashsale.model.FlashSaleProduct;
import com.flashsale.model.Order;
import com.flashsale.model.User;
import com.flashsale.repository.FlashSaleProductRepository;
import com.flashsale.repository.OrderRepository;
import com.flashsale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private FlashSaleProductRepository flashSaleProductRepository;
    @Autowired
    private UserRepository userRepository;

    // This is the new logic for placing an order
    @Transactional // This makes sure the stock update and order creation happen together
    public Order placeOrder(Order orderDetails, int fspId, int userId) {
        
        // 1. Find the flash sale product being purchased
        FlashSaleProduct fsp = flashSaleProductRepository.findById(fspId)
                .orElseThrow(() -> new RuntimeException("Flash Sale Product not found"));

        // 2. Check if stock is available
        if (fsp.getStockQuantity() < orderDetails.getQuantity()) {
            throw new RuntimeException("Not enough stock available!");
        }

        // 3. Update the stock
        fsp.setStockQuantity(fsp.getStockQuantity() - orderDetails.getQuantity());
        flashSaleProductRepository.save(fsp); // Save the updated stock

        /// 4. Find the user (for history)
    // User ID 2 should now exist because of CommandLineRunner in SecurityConfig
    User customer = userRepository.findById(userId) // userId is passed in as 2
            .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found"));

        // 5. Complete the order details
        orderDetails.setUser(customer);
        orderDetails.setFlashSaleProduct(fsp);
        
        // 6. Calculate total price
        BigDecimal quantity = new BigDecimal(orderDetails.getQuantity());
        BigDecimal total = fsp.getDiscountedPrice().multiply(quantity);
        orderDetails.setTotalAmount(total);

        // 7. Save the new order
        return orderRepository.save(orderDetails);
    }

    // This is for the history page
    public List<Order> getOrderHistory(int userId) {
        return orderRepository.findByUserUserIdOrderByOrderDateDesc(userId);
    }
    
    public Order getOrderById(int orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }
}