package com.sadhik.mongodb.repo;


import com.sadhik.mongodb.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends MongoRepository<Order, String> {


    Optional<Order> findByOrderId(String orderId);
}
