package com.talibansari0104.producer.controller;

import com.talibansari0104.producer.entity.Order;
import com.talibansari0104.producer.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/add")
    public String addMsg(@RequestBody Order order){
        return orderService.addMessage(order);
    }
}
