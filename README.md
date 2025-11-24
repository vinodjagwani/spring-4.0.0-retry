# Spring Boot 4 Resilience Demo

This project demonstrates **resilient service patterns** in Spring Boot 4.0.0 using the new native resilience annotations:

- `@Retryable` — automatically retries failing method calls
- `@ConcurrencyLimit` — limits the number of concurrent method executions

---

## Features

- Automatic retries with exponential backoff
- Concurrency control to protect downstream services
- Logging of retries and active concurrent calls
- Fully Spring-native, no additional libraries required

---

## Example Service

```java
@Service
public class TestService {

    @Retryable(
        includes = {RuntimeException.class},
        maxRetries = 4,
        delayString = "500ms",
        multiplier = 1.5,
        maxDelay = 3000
    )
    @ConcurrencyLimit(limit = 5)
    public String callRemote() {
        System.out.println("Executing remote call...");
        throw new RuntimeException("Remote API failure");
    }
}
