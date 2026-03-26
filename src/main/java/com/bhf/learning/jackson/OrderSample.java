package com.bhf.learning.jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class OrderSample {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static String toJson(Order o) throws JsonProcessingException {
        return MAPPER.writeValueAsString(o);
    }

    public static Order fromJson(String json) throws JsonProcessingException {
        return MAPPER.readValue(json, Order.class);
    }

    public static void main(String[] args) throws Exception {
        Item it = new Item("Widget", 2, 9.99);
        java.time.LocalDateTime created = java.time.LocalDateTime.now();
        Order order = new Order("order-1", java.util.List.of(it), created);

        String json = toJson(order);
        System.out.println("Serialized Order JSON:");
        System.out.println(json);

        Order parsed = fromJson(json);
        System.out.println("Parsed Order object:");
        System.out.println(parsed);
    }
}
