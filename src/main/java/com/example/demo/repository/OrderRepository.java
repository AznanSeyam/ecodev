package com.example.demo.repository;

import com.example.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    boolean existsByUserIdAndGameId(Integer userId, Integer gameId);
    List<Order> findByUserIdOrderByPurchaseDateDesc(Integer userId);
}