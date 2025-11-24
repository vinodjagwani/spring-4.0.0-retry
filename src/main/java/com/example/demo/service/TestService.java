package com.example.demo.service;

import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class TestService {


    @Retryable(
            includes = {RuntimeException.class},
            maxRetries = 4,
            delayString = "500ms",
            multiplier = 1.5,
            maxDelay = 3000
    )
    @ConcurrencyLimit(
            limit = 5      // only 5 threads allowed
    )
    public String callRemote() {
        System.out.println("Executing remote call...");
        throw new RuntimeException("Remote API failure");
    }
}

