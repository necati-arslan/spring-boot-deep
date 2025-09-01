package com.example.resilience.client;

import org.springframework.stereotype.Component;

@Component
public class SlowApiClient {

    public String callSlow(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted");
        }
        return "ok after " + ms + "ms";
    }
}
