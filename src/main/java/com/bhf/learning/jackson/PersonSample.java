package com.bhf.learning.jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PersonSample {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String toJson(Person p) throws JsonProcessingException {
        return MAPPER.writeValueAsString(p);
    }

    public static Person fromJson(String json) throws JsonProcessingException {
        return MAPPER.readValue(json, Person.class);
    }

    public static void main(String[] args) throws Exception {
        Person p = new Person("Alice", 30);
        String json = toJson(p);
        System.out.println("Serialized Person JSON:");
        System.out.println(json);

        Person parsed = fromJson(json);
        System.out.println("Parsed Person object:");
        System.out.println(parsed);
    }
}
