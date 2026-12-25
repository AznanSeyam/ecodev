package com.example.demo.service.impl;

import com.example.demo.dto.order.OrderDto;
import com.example.demo.entity.Game;
import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.OrderStatus;
import com.example.demo.repository.GameRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;

    private OrderDto toDto(Order order) {
        return new OrderDto(
                order.getId(),
                order.getGame() != null ? order.getGame().getTitle() : "",
                order.getAmountPaid(),
                order.getPurchaseDate(),
                order.getStatus().name()
        );
    }

    @Override
    @Transactional
    public Optional<OrderDto> buyGame(Integer userId, Integer gameId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        Optional<Game> optionalGame = gameRepository.findById(gameId);

        if (optionalUser.isEmpty() || optionalGame.isEmpty()) {
            return Optional.empty();
        }

        if (orderRepository.existsByUserIdAndGameId(userId, gameId)) {
            return Optional.empty();
        }

        User user = optionalUser.get();
        Game game = optionalGame.get();
        BigDecimal price = BigDecimal.valueOf(game.getPrice());

        if (user.getWalletBalance().compareTo(price) < 0) {
            return Optional.empty();
        }

        user.setWalletBalance(user.getWalletBalance().subtract(price));
        userRepository.save(user);

        Order order = Order.builder()
                .user(user)
                .game(game)
                .amountPaid(price)
                .purchaseDate(Instant.now())
                .status(OrderStatus.COMPLETED)
                .build();

        return Optional.of(toDto(orderRepository.save(order)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getMyOrders(Integer userId) {
        return orderRepository.findByUserIdOrderByPurchaseDateDesc(userId).stream()
                .map(this::toDto)
                .toList();
    }
}