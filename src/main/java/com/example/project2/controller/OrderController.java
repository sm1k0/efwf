package com.example.project2.controller;

import com.example.project2.model.Order;
import com.example.project2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class OrderController {

    @Autowired private OrderService orderService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/orders")
    public String listOrders(Authentication auth, Model model) {
        List<Order> orders = orderService.findByUserUsername(auth.getName());
        model.addAttribute("orders", orders);
        return "orders/list";
    }
}