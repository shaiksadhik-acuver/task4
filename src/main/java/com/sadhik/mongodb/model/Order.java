package com.sadhik.mongodb.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Document(value = "orderDb")
public class Order {

    @Id
    private String id;


    private String orderId;

    private List<Event> events = new ArrayList<>();


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void addEvent(Event e) {
        this.events.add(e);
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }

    public Order() {
    }

    public Order(String orderId) {
        this.orderId = orderId;
    }

    public static class Event {
        private String type; // e.g. orderPlaced, orderPaid, orderShipped
        private Instant timestamp;
        private Map<String, Object> payload; // schema-less payload

        public Event() {}

        public Event(String type, Instant timestamp, Map<String, Object> payload) {
            this.type = type;
            this.timestamp = timestamp;
            this.payload = payload;
        }

        // getters & setters
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public Instant getTimestamp() { return timestamp; }
        public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

        public Map<String, Object> getPayload() { return payload; }
        public void setPayload(Map<String, Object> payload) { this.payload = payload; }
    }




}
