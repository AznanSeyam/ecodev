package com.example.demo.service;

import com.example.demo.dto.order.OrderDto;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Optional<OrderDto> buyGame(Integer userId, Integer gameId);
    List<OrderDto> getMyOrders(Integer userId);
}