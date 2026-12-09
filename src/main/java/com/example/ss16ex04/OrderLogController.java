package com.example.ss16ex04;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Exposes a sample order endpoint to verify custom metadata fields in JSON logs.
 */
@RestController
public class OrderLogController {

    private static final Logger log = LoggerFactory.getLogger(OrderLogController.class);

    @GetMapping("/api/orders/test")
    public Map<String, String> testOrderLog() {
        log.info("Order created successfully: orderId=ORD-2026-0001 amount=499000");
        return Map.of("status", "logged", "orderId", "ORD-2026-0001");
    }
}
