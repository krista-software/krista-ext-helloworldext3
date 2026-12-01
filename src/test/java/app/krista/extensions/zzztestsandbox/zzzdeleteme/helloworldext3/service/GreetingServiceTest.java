package app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {

    @Test
    void getGreetingReturnsTheFixedWelcomeMessage() {
        GreetingService service = new GreetingService();

        assertEquals("Welcome to Krista", service.getGreeting());
    }
}
