package io.miragon.agentic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

/**
 * Not part of the exercise: checks that the application starts, for example that no bean is missing.
 * Job workers are off, so the test never calls a Camunda engine.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT, properties = "camunda.client.worker.defaults.enabled=false")
class AgenticApplicationStartTest {

    @Test
    void applicationStarts() {
    }
}
