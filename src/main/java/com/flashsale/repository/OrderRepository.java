package com.flashsale.repository;

import com.flashsale.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    
    // New method for the "History" page
    // Finds all orders placed by a specific user
    List<Order> findByUserUserIdOrderByOrderDateDesc(int userId);
}