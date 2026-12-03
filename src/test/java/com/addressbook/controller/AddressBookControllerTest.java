/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC1 (DTO and Model Controller Tests)
 * Author: Deepanwitha
 * Description:
 *   Unit tests verifying AddressBookController endpoints with AddressBookDTO and Model mapping.
 */

package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link AddressBookController} (Section 2 - UC1).
 */
class AddressBookControllerTest {

    private AddressBookController controller;

    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
    }

    @Test
    void testGetAllContacts() {
        ResponseEntity<List<AddressBookDTO>> response = controller.getAllContacts();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void testGetContactById() {
        ResponseEntity<AddressBookDTO> response = controller.getContactById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Sample", response.getBody().getFirstName());
    }

    @Test
    void testCreateContact() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210");

        ResponseEntity<AddressBookDTO> response = controller.createContact(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Deepanwitha", response.getBody().getFirstName());
    }

    @Test
    void testUpdateContact() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9999999999");

        ResponseEntity<AddressBookDTO> response = controller.updateContact(1, dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("9999999999", response.getBody().getPhoneNumber());
    }

    @Test
    void testDeleteContact() {
        ResponseEntity<String> response = controller.deleteContact(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().contains("successful"));
    }
}
