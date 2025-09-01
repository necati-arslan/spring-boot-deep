package com.example.testapp.container;

import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DbContainerIntegrationTest {

    @Test
    void postgres_container_should_start() {
        try (PostgreSQLContainer<?> pg = new PostgreSQLContainer<>("postgres:16")) {
            pg.start();
            assertTrue(pg.isRunning());
        }
    }
}
