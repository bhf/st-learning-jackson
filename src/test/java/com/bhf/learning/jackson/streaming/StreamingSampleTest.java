package com.bhf.learning.jackson.streaming;

import com.bhf.learning.jackson.Person;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StreamingSampleTest {

    @Test
    void writeAndReadNdjson() throws Exception {
        List<Person> people = Arrays.asList(new Person("Alice", 30), new Person("Bob", 25));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        StreamingSample.writePeople(baos, people);

        ByteArrayInputStream in = new ByteArrayInputStream(baos.toByteArray());
        List<Person> parsed = StreamingSample.readPeople(in);

        assertEquals(people, parsed);
    }
}
