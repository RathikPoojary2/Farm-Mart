package com.example.demo.exception;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testRuntimeException() {
        RuntimeException ex = new RuntimeException("Test Error");

        ResponseEntity<?> response = handler.handleRuntime(ex);

        Map<String, String> result = (Map<String, String>) response.getBody();

        assertEquals("Test Error", result.get("message")); // 🔥 FIXED KEY
    }

    @Test
    void testValidationException() {
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "object");

        bindingResult.addError(new FieldError("object", "mobile", "Mobile is required"));

        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<?> response = handler.handleValidation(ex);

        Map<String, String> errors = (Map<String, String>) response.getBody();

        assertEquals("Mobile is required", errors.get("mobile"));
    }
}