package com.bhf.learning.jackson;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonSampleTest {

    @Test
    void serializeAndDeserializePerson() throws Exception {
        Person p = new Person("Alice", 30);
        String json = PersonSample.toJson(p);
        Person parsed = PersonSample.fromJson(json);
        assertEquals(p, parsed);
    }
}
