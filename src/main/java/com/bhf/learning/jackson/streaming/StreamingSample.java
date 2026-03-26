package com.bhf.learning.jackson.streaming;

import com.bhf.learning.jackson.Person;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamingSample {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final JsonFactory FACTORY = new JsonFactory();

    /**
     * Write newline-delimited JSON (NDJSON) of Person objects to the provided OutputStream.
     */
    public static void writePeople(OutputStream out, List<Person> people) throws IOException {
        try (JsonGenerator gen = FACTORY.createGenerator(out)) {
            for (Person p : people) {
                MAPPER.writeValue(gen, p);
                gen.writeRaw('\n');
            }
            gen.flush();
        }
    }

    /**
     * Read newline-delimited JSON (NDJSON) of Person objects from the provided InputStream.
     */
    public static List<Person> readPeople(InputStream in) throws IOException {
        List<Person> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                result.add(MAPPER.readValue(line, Person.class));
            }
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        List<Person> people = Arrays.asList(new Person("Alice", 30), new Person("Bob", 25));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writePeople(baos, people);

        System.out.println("NDJSON output:");
        System.out.println(baos.toString());

        List<Person> parsed = readPeople(new ByteArrayInputStream(baos.toByteArray()));
        System.out.println("Parsed back:");
        parsed.forEach(System.out::println);
    }
}
