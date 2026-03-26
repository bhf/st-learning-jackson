package com.bhf.learning.jackson.polymorphic;

import java.util.Objects;

public class Cat extends Animal {
    private String color;
    private boolean likesCream;

    public Cat() { super(); }

    public Cat(String name, String color, boolean likesCream) {
        super(name);
        this.color = color;
        this.likesCream = likesCream;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isLikesCream() {
        return likesCream;
    }

    public void setLikesCream(boolean likesCream) {
        this.likesCream = likesCream;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cat cat = (Cat) o;
        return likesCream == cat.likesCream && Objects.equals(getName(), cat.getName()) && Objects.equals(color, cat.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), color, likesCream);
    }

    @Override
    public String toString() {
        return "Cat{" + "name='" + getName() + '\'' + ", color='" + color + '\'' + ", likesCream=" + likesCream + '}';
    }
}
