/*
 * Project Name: AddressBookApp
 * Use Case: Section 1 - UC2 (Unit Tests for REST Controller)
 * Author: Deepanwitha
 * Description:
 *   Verifies HTTP status codes and response payloads for GET, POST, PUT,
 *   and DELETE endpoints in AddressBookController.
 */

package com.addressbook.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link AddressBookController} (Section 1 - UC2).
 */
class AddressBookControllerTest {

    private AddressBookController addressBookController;

    @BeforeEach
    void setUp() {
        addressBookController = new AddressBookController();
    }

    @Test
    void testGetAllContacts() {
        ResponseEntity<Map<String, Object>> response = addressBookController.getAllContacts();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("GET Request Successful", response.getBody().get("message"));
    }

    @Test
    void testGetContactById() {
        ResponseEntity<Map<String, Object>> response = addressBookController.getContactById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().get("id"));
        assertEquals("GET Contact Successful", response.getBody().get("message"));
    }

    @Test
    void testCreateContact() {
        Map<String, Object> contact = Map.of(
                "firstName", "Deepanwitha",
                "lastName", "Chennamsetti",
                "phoneNumber", "9876543210"
        );

        ResponseEntity<Map<String, Object>> response = addressBookController.createContact(contact);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("POST Request Successful", response.getBody().get("message"));
        assertEquals(contact, response.getBody().get("contact"));
    }

    @Test
    void testUpdateContact() {
        Map<String, Object> updatedContact = Map.of(
                "firstName", "Deepanwitha",
                "lastName", "Chennamsetti",
                "phoneNumber", "9999999999"
        );

        ResponseEntity<Map<String, Object>> response = addressBookController.updateContact(1, updatedContact);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().get("id"));
        assertEquals(updatedContact, response.getBody().get("updatedContact"));
        assertEquals("PUT Request Successful", response.getBody().get("message"));
    }

    @Test
    void testDeleteContact() {
        ResponseEntity<Map<String, Object>> response = addressBookController.deleteContact(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().get("id"));
        assertEquals("DELETE Request Successful", response.getBody().get("message"));
    }
}
