package app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3.service;

import org.jvnet.hk2.annotations.Service;

/**
 * Framework-free business logic for the Say Hello request: a fixed greeting message. There is no
 * external system to call for this sample extension.
 */
@Service
public class GreetingService {

    static final String GREETING = "Welcome to Krista";

    public String getGreeting() {
        return GREETING;
    }
}
