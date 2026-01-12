package com.sadhik.mongodb.service;


import com.sadhik.mongodb.model.Order;
import com.sadhik.mongodb.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    OrderRepo repo;


    public ResponseEntity<Map<String, Object>> getOrder(String orderId) {

       Optional<Order> optional =  repo.findByOrderId(orderId);

        System.out.println(optional + " optional");
        if (optional.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Order doc = optional.get();

        Map<String,Object> result = new HashMap<>();

        result.put("orderId", doc.getOrderId());
        result.put("events", doc.getEvents());

        return new ResponseEntity<>(result,HttpStatus.OK);


    }

    public ResponseEntity<String> createOrder(Order order) {

        repo.save(order);

        return new ResponseEntity<>("Order created", HttpStatus.OK);
    }

    public Order recordEvent(String orderId, Order.Event event) {

        Order doc = repo.findByOrderId(orderId).orElseGet(() -> new Order(orderId));

        if (event.getTimestamp() == null) {
            event.setTimestamp(Instant.now());
        }

        // Add event to list
        doc.addEvent(event);

        // Save order back to MongoDB
        return repo.save(doc);

    }
}
