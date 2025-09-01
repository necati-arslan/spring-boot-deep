package com.example.resilience.controller;

import com.example.resilience.client.SlowApiClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.concurrent.*;

@RestController
public class SlowController {

    private final SlowApiClient client;
    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    public SlowController(SlowApiClient client) {
        this.client = client;
    }

    @GetMapping("/slow")
    public ResponseEntity<String> slow(@RequestParam(defaultValue = "2000") int ms,
                                       @RequestParam(defaultValue = "1000") int timeoutMs) throws Exception {
        Future<String> f = pool.submit(() -> client.callSlow(ms));
        try {
            String result = f.get(timeoutMs, TimeUnit.MILLISECONDS);
            return ResponseEntity.ok(result);
        } catch (TimeoutException te) {
            f.cancel(true);
            return ResponseEntity.status(504).body("timeout after " + timeoutMs + "ms");
        }
    }
}
