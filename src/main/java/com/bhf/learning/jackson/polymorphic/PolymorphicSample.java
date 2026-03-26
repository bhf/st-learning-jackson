package com.bhf.learning.jackson.polymorphic;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class PolymorphicSample {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String toJson(List<Animal> animals) throws Exception {
        // Use a TypeReference so Jackson treats elements as the declared base type
        return MAPPER.writerFor(new com.fasterxml.jackson.core.type.TypeReference<List<Animal>>(){}).writeValueAsString(animals);
    }

    public static List<Animal> fromJson(String json) throws Exception {
        return MAPPER.readValue(json, new TypeReference<List<Animal>>(){});
    }

    public static void main(String[] args) throws Exception {
        List<Animal> animals = List.of(
                new Dog("Rex", "Labrador", 8),
                new Cat("Mittens", "tabby", true)
        );

        String json = toJson(animals);
        System.out.println("Polymorphic JSON:");
        System.out.println(json);

        List<Animal> parsed = fromJson(json);
        System.out.println("Parsed back:");
        parsed.forEach(System.out::println);
    }
}
