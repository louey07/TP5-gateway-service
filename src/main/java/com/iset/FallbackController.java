package com.iset;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class FallbackController {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/salatFallback")
    public ResponseEntity<String> salatFallback() {
        return createErrorResponse(
            "Prayer times service is temporarily unavailable. Please try again later.",
            "muslim-salat-api"
        );
    }
    
    @GetMapping("/inventoryFallback")
    public ResponseEntity<String> inventoryFallback() {
        return createErrorResponse(
            "Inventory Service is temporarily unavailable. Please try again later.",
            "inventory-service"
        );
    }
    
    @GetMapping("/customerFallback")
    public ResponseEntity<String> customerFallback() {
        return createErrorResponse(
            "Customer Service is temporarily unavailable. Please try again later.",
            "customer-service"
        );
    }

    private ResponseEntity<String> createErrorResponse(String message, String service) {
        try {
            // Create a structured error response
            ErrorResponse errorResponse = new ErrorResponse(
                "error",
                message,
                java.time.LocalDateTime.now().toString(),
                service
            );
            
            // Convert to pretty JSON
            String prettyJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(errorResponse);
            
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(prettyJson);
                    
        } catch (JsonProcessingException e) {
            // Fallback simple response if JSON processing fails
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("{\n  \"status\": \"error\",\n  \"message\": \"" + message + "\"\n}");
        }
    }

    // Inner class to represent error response structure
    private static class ErrorResponse {
        private String status;
        private String message;
        private String timestamp;
        private String service;

        public ErrorResponse(String status, String message, String timestamp, String service) {
            this.status = status;
            this.message = message;
            this.timestamp = timestamp;
            this.service = service;
        }

        // Getters for Jackson serialization
        public String getStatus() { return status; }
        public String getMessage() { return message; }
        public String getTimestamp() { return timestamp; }
        public String getService() { return service; }

        // Setters (optional, but good practice)
        public void setStatus(String status) { this.status = status; }
        public void setMessage(String message) { this.message = message; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
        public void setService(String service) { this.service = service; }
    }
}