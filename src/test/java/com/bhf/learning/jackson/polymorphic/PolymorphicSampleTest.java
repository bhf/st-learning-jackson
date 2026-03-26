package com.bhf.learning.jackson.polymorphic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PolymorphicSampleTest {

    @Test
    void serializeAndDeserializePolymorphicList() throws Exception {
        List<Animal> animals = List.of(new Dog("Rex", "Labrador", 8), new Cat("Mittens", "tabby", true));
        String json = PolymorphicSample.toJson(animals);
        List<Animal> parsed = PolymorphicSample.fromJson(json);
        assertEquals(animals.size(), parsed.size());
        assertEquals(animals.get(0).getClass(), parsed.get(0).getClass());
        assertEquals(animals.get(1).getClass(), parsed.get(1).getClass());
        assertEquals(animals, parsed);
    }
}
