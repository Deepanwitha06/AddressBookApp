/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC2 (Service Layer Unit Tests)
 * Author: Deepanwitha
 * Description:
 *   Verifies AddressBookServiceImpl business logic using JUnit 5.
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link AddressBookServiceImpl} (Section 2 - UC2).
 */
class AddressBookServiceImplTest {

    private AddressBookServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new AddressBookServiceImpl();
    }

    @Test
    void testGetAllContacts() {
        List<AddressBookDTO> contacts = service.getAllContacts();

        assertNotNull(contacts);
        assertTrue(contacts.isEmpty());
    }

    @Test
    void testGetContactById() {
        AddressBookDTO response = service.getContactById(1);

        assertNotNull(response);
        assertEquals("Sample", response.getFirstName());
        assertEquals("Contact", response.getLastName());
    }

    @Test
    void testCreateContact() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210");

        AddressBookDTO response = service.createContact(dto);

        assertNotNull(response);
        assertEquals("Deepanwitha", response.getFirstName());
        assertEquals("Chennamsetti", response.getLastName());
        assertEquals("9876543210", response.getPhoneNumber());
    }

    @Test
    void testUpdateContact() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9999999999");

        AddressBookDTO response = service.updateContact(1, dto);

        assertNotNull(response);
        assertEquals("9999999999", response.getPhoneNumber());
    }

    @Test
    void testDeleteContact() {
        String response = service.deleteContact(1);

        assertTrue(response.contains("successful"));
    }
}
