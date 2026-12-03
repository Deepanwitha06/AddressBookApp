/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC2 (Controller Unit Tests with Mocked Service)
 * Author: Deepanwitha
 * Description:
 *   Tests AddressBookController endpoints using Mockito to mock AddressBookService.
 */

package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.service.AddressBookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link AddressBookController} with mocked {@link AddressBookService}.
 */
@ExtendWith(MockitoExtension.class)
class AddressBookControllerTest {

    @Mock
    private AddressBookService addressBookService;

    @InjectMocks
    private AddressBookController controller;

    private AddressBookDTO sampleDTO;

    @BeforeEach
    void setUp() {
        sampleDTO = new AddressBookDTO("Deepanwitha", "Chennamsetti", "9876543210");
    }

    @Test
    void testGetAllContacts() {
        when(addressBookService.getAllContacts()).thenReturn(Collections.emptyList());

        ResponseEntity<List<AddressBookDTO>> response = controller.getAllContacts();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        verify(addressBookService).getAllContacts();
    }

    @Test
    void testGetContactById() {
        when(addressBookService.getContactById(1)).thenReturn(sampleDTO);

        ResponseEntity<AddressBookDTO> response = controller.getContactById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Deepanwitha", response.getBody().getFirstName());
        verify(addressBookService).getContactById(1);
    }

    @Test
    void testCreateContact() {
        when(addressBookService.createContact(sampleDTO)).thenReturn(sampleDTO);

        ResponseEntity<AddressBookDTO> response = controller.createContact(sampleDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Deepanwitha", response.getBody().getFirstName());
        verify(addressBookService).createContact(sampleDTO);
    }

    @Test
    void testUpdateContact() {
        when(addressBookService.updateContact(1, sampleDTO)).thenReturn(sampleDTO);

        ResponseEntity<AddressBookDTO> response = controller.updateContact(1, sampleDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("9876543210", response.getBody().getPhoneNumber());
        verify(addressBookService).updateContact(1, sampleDTO);
    }

    @Test
    void testDeleteContact() {
        when(addressBookService.deleteContact(1)).thenReturn("DELETE request successful for ID: 1");

        ResponseEntity<String> response = controller.deleteContact(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().contains("successful"));
        verify(addressBookService).deleteContact(1);
    }
}
