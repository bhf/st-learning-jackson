<a id="top"></a>
[![StayTuned](https://img.shields.io/badge/~%24-StayTuned_-000000?style=flat&labelColor=000000&color=000000)](https://sanjeev.pages.dev)

# st-learning-jackons

Small learning examples for Jackson mapping.

## Running Tests

Build, run the sample applications, or run tests with the Gradle wrapper (recommended):

```bash
# Run the test suite
./gradlew test
```

## Samples added

- Package: `com.bhf.learning.jackson`
- `Person` + `PersonSample` — basic POJO mapping (serialize/deserialize)
- `Order`, `Item` + `OrderSample` — nested objects and Java Time mapping

Run `./gradlew test` to execute the included unit tests for each sample.

## Running samples

Each sample provides a `main()` you can run directly.

- Run `PersonSample`:

```bash
./gradlew run -PmainClass=com.bhf.learning.jackson.PersonSample
```

- Run `OrderSample`:

```bash
./gradlew run -PmainClass=com.bhf.learning.jackson.OrderSample
```

### Streaming sample

There's a streaming example that writes and reads newline-delimited JSON (NDJSON) using Jackson's streaming APIs.

- Run the streaming sample:

```bash
./gradlew run -PmainClass=com.bhf.learning.jackson.streaming.StreamingSample
```

This prints NDJSON and demonstrates incremental parsing of multiple objects.

### Polymorphic sample

This sample demonstrates Jackson polymorphic mapping using `@JsonTypeInfo` and `@JsonSubTypes`. It serializes a list of `Animal` (concrete `Dog` and `Cat`) and deserializes them back to the correct subtype.

Run it:

```bash
./gradlew run -PmainClass=com.bhf.learning.jackson.polymorphic.PolymorphicSample
```
