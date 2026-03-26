package com.bhf.learning.jackson.polymorphic;

import java.util.Objects;

public class Dog extends Animal {
    private String breed;
    private int barkVolume;

    public Dog() {
        super();
    }

    public Dog(String name, String breed, int barkVolume) {
        super(name);
        this.breed = breed;
        this.barkVolume = barkVolume;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getBarkVolume() {
        return barkVolume;
    }

    public void setBarkVolume(int barkVolume) {
        this.barkVolume = barkVolume;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return barkVolume == dog.barkVolume && Objects.equals(getName(), dog.getName()) && Objects.equals(breed, dog.breed);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), breed, barkVolume);
    }

    @Override
    public String toString() {
        return "Dog{" + "name='" + getName() + '\'' + ", breed='" + breed + '\'' + ", barkVolume=" + barkVolume + '}';
    }
}
