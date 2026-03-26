package com.bhf.learning.jackson;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderSampleTest {

    @Test
    void serializeAndDeserializeOrderWithDate() throws Exception {
        Item it = new Item("Widget", 2, 9.99);
        LocalDateTime created = LocalDateTime.of(2020, 1, 2, 3, 4, 5);
        Order order = new Order("order-1", Arrays.asList(it), created);

        String json = OrderSample.toJson(order);
        Order parsed = OrderSample.fromJson(json);

        assertEquals(order, parsed);
    }
}
