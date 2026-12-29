package io.camunda.example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

/**
 * Not part of the exercise: checks that the application starts, for example that no bean is missing.
 * Job workers and the polling for process definitions are off, so the test never calls a Camunda engine.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT, properties = {
        "camunda.client.worker.defaults.enabled=false",
        "camunda.connector.polling.enabled=false"
})
class LocalConnectorRuntimeStartTest {

    @Test
    void applicationStarts() {
    }
}
