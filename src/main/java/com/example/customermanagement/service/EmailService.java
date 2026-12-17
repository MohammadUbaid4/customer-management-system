
package com.example.customermanagement.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmailService.class);

    @Async("taskExecutor")
    public void sendWelcomeEmail(String email, String name) {

        logger.info("Welcome email task started for: {}", email);

        try {
            Thread.sleep(5000); // Simulate email sending delay

            logger.info("Welcome email sent successfully to: {} ({})",
                    name, email);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Welcome email task interrupted for: {}", email);
        }
    }
}
