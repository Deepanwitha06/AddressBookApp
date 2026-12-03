/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (Global Exception Handler Unit Tests)
 * Author: Deepanwitha
 * Description:
 *   Verifies that GlobalExceptionHandler maps ContactNotFoundException to HTTP 404.
 */

package com.addressbook.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link GlobalExceptionHandler}.
 */
class GlobalExceptionHandlerTest {

    @Test
    void testHandleContactNotFoundReturns404() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        ContactNotFoundException exception = new ContactNotFoundException("Contact not found with ID: 99");

        ResponseEntity<Map<String, String>> response = handler.handleContactNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Contact Not Found", response.getBody().get("error"));
        assertEquals("Contact not found with ID: 99", response.getBody().get("message"));
    }
}
