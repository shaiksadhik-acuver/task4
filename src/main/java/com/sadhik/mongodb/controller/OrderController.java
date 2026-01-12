package com.sadhik.mongodb.controller;


import com.sadhik.mongodb.model.Order;
import com.sadhik.mongodb.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping("/{orderId}")
    public ResponseEntity<Map<String,Object>> getOrderById(@PathVariable String orderId) {


        return orderService.getOrder(orderId);


    }


    @PostMapping()
    public ResponseEntity<String> createOrder(@RequestBody Order order) {


        return orderService.createOrder(order);


    }


    @PostMapping("/{orderId}/events")
    public ResponseEntity<?> postEvent(
            @PathVariable String orderId,
            @RequestBody Order.Event event
    ) {
        Order saved = orderService.recordEvent(orderId, event);
        return ResponseEntity.ok(saved);
    }

}
