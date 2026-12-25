package com.example.demo.controller;

import com.example.demo.dto.order.OrderDto;
import com.example.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/buy/{gameId}")
    public ResponseEntity<?> buyGame(@PathVariable Integer gameId, Authentication authentication) {
        Integer userId = Integer.parseInt(authentication.getName());
        return orderService.buyGame(userId, gameId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest()
                        .body("Purchase failed. Maybe insufficient balance, game not found, or already purchased."));
    }

    @GetMapping("/my-orders")
    public ResponseEntity<List<OrderDto>> getMyOrders(Authentication authentication) {
        Integer userId = Integer.parseInt(authentication.getName());
        return ResponseEntity.ok(orderService.getMyOrders(userId));
    }
}