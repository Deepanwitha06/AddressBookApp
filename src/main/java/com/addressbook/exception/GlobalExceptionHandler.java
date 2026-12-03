/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (In-Memory Storage and Exception Handling)
 * Author: Deepanwitha
 * Description:
 *   Global exception handler translating domain exceptions into structured HTTP responses.
 */

package com.addressbook.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Translates application exceptions into RESTful HTTP error responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles requests targeting a contact that does not exist.
     *
     * @param exception thrown {@link ContactNotFoundException}
     * @return HTTP 404 Not Found with error details
     */
    @ExceptionHandler(ContactNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleContactNotFound(
            ContactNotFoundException exception) {
        Map<String, String> errorResponse = Map.of(
                "error", "Contact Not Found",
                "message", exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }
}
