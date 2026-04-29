package ru.netology.demospringboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DemoSpringBootApplicationTests {

    @Autowired
    TestRestTemplate restTemplate;

    static GenericContainer<?> devApp =
            new GenericContainer<>("devapp")
                    .withExposedPorts(8080);

    static GenericContainer<?> prodApp =
            new GenericContainer<>("prodapp")
                    .withExposedPorts(8081);

    @BeforeAll
    static void setUp() {
        devApp.start();
        prodApp.start();
    }

    @Test
    void testDevProfile() {
        Integer port = devApp.getMappedPort(8080);

        ResponseEntity<String> response =
                restTemplate.getForEntity("http://localhost:" + port + "/profile", String.class);

        assertEquals("Current profile is dev", response.getBody());
    }

    @Test
    void testProdProfile() {
        Integer port = prodApp.getMappedPort(8081);

        ResponseEntity<String> response =
                restTemplate.getForEntity("http://localhost:" + port + "/profile", String.class);

        assertEquals("Current profile is production", response.getBody());
    }

}
