/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (In-Memory CRUD and Exception Tests)
 * Author: Deepanwitha
 * Description:
 *   Tests in-memory CRUD operations and ContactNotFoundException handling in AddressBookServiceImpl.
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.exception.ContactNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link AddressBookServiceImpl} (Section 2 - UC3).
 */
class AddressBookServiceImplTest {

    private AddressBookServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new AddressBookServiceImpl();
    }

    @Test
    void testGetAllContactsWhenEmpty() {
        List<AddressBookDTO> contacts = service.getAllContacts();

        assertNotNull(contacts);
        assertTrue(contacts.isEmpty());
    }

    @Test
    void testCreateContact() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210");

        AddressBookDTO response = service.createContact(dto);

        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals("Deepanwitha", response.getFirstName());
        assertEquals("Chennamsetti", response.getLastName());
        assertEquals("9876543210", response.getPhoneNumber());
    }

    @Test
    void testGetAllContacts() {
        service.createContact(new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210"));
        service.createContact(new AddressBookDTO("Rahul", "Sharma", "9876500000"));

        List<AddressBookDTO> contacts = service.getAllContacts();

        assertEquals(2, contacts.size());
        assertEquals("Deepanwitha", contacts.get(0).getFirstName());
        assertEquals("Rahul", contacts.get(1).getFirstName());
    }

    @Test
    void testGetContactById() {
        AddressBookDTO created = service.createContact(
                new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210")
        );

        AddressBookDTO response = service.getContactById(created.getId());

        assertEquals(created.getId(), response.getId());
        assertEquals("Deepanwitha", response.getFirstName());
    }

    @Test
    void testUpdateContact() {
        AddressBookDTO created = service.createContact(
                new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210")
        );

        AddressBookDTO updatedDTO = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9999999999");

        AddressBookDTO response = service.updateContact(created.getId(), updatedDTO);

        assertEquals(created.getId(), response.getId());
        assertEquals("9999999999", response.getPhoneNumber());
        assertEquals("Deepanwitha", response.getFirstName());
    }

    @Test
    void testDeleteContact() {
        AddressBookDTO created = service.createContact(
                new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210")
        );

        String response = service.deleteContact(created.getId());

        assertTrue(response.contains("deleted successfully"));
        assertTrue(service.getAllContacts().isEmpty());
    }

    @Test
    void testGetContactByInvalidId() {
        assertThrows(ContactNotFoundException.class, () -> service.getContactById(100));
    }

    @Test
    void testUpdateContactWithInvalidId() {
        AddressBookDTO dto = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210");

        assertThrows(ContactNotFoundException.class, () -> service.updateContact(100, dto));
    }

    @Test
    void testDeleteContactWithInvalidId() {
        assertThrows(ContactNotFoundException.class, () -> service.deleteContact(100));
    }
}
