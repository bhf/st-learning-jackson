package com.bhf.learning.jackson;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Order {
    private String id;
    private List<Item> items;
    private LocalDateTime createdAt;

    public Order() {
    }

    public Order(String id, List<Item> items, LocalDateTime createdAt) {
        this.id = id;
        this.items = items;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id) && Objects.equals(items, order.items) && Objects.equals(createdAt, order.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, items, createdAt);
    }
}
