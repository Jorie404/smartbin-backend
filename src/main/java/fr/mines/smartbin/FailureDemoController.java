
package fr.mines.smartbin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simulates an application failure for monitoring tests.
 */
@RestController
@ConditionalOnProperty(name = "smartbin.demo.enabled",
        havingValue = "true")
public class FailureDemoController {

    private static final Logger log =
            LoggerFactory.getLogger(FailureDemoController.class);

    /**
     * Returns an intentional HTTP 500 error.
     *
     * @return simulated error response
     */
    @GetMapping("/api/demo/failure")
    public ResponseEntity<String> simulateFailure() {
        log.error("Simulated SmartBin application failure");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Simulated failure");
    }
}
