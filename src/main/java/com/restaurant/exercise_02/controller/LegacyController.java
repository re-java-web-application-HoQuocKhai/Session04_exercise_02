package com.restaurant.exercise_02.controller;

import com.restaurant.exercise_02.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller("legacyControllerBai2")
public class LegacyController {

    private final OrderService orderService;
    @Autowired
    public LegacyController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/bai2/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/bai2/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenuByCategory(
            @RequestParam( value = "category",  required = false, defaultValue = "chay") String category
    ) {
        return orderService.getMenuByCategory(category);
    }
}
