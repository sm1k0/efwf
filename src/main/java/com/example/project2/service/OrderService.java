package com.example.project2.service;

import com.example.project2.model.*;
import com.example.project2.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GameRepository gameRepository;

    public List<Order> findByUserUsername(String username) {
        return orderRepository.findByUserUsername(username);
    }

    public void createOrder(String username, Long gameId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found: " + gameId));

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());

        OrderItem item = new OrderItem();
        item.setGame(game);
        item.setQuantity(1);
        item.setPrice(game.getPrice());

        // Сохраняем order → получаем ID
        order = orderRepository.save(order);

        // Привязываем item к order
        item.setOrder(order);
        orderItemRepository.save(item);

        // Обновляем order.items
        List<OrderItem> items = new ArrayList<>();
        items.add(item);
        order.setItems(items);
        orderRepository.save(order);
    }
}