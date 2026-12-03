/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC2 (Delegate REST Requests to Service Layer)
 * Author: Deepanwitha
 * Description:
 *   Handles REST requests and delegates business operations to AddressBookService.
 */

package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.service.AddressBookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller delegating Address Book operations to {@link AddressBookService}.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private static final Logger logger = LoggerFactory.getLogger(AddressBookController.class);

    private final AddressBookService addressBookService;

    /**
     * Injects the Address Book service via constructor injection.
     *
     * @param addressBookService service handling contact operations
     */
    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    /**
     * Retrieves all contacts.
     *
     * @return HTTP 200 with list of contact DTOs
     */
    @GetMapping({"", "/"})
    public ResponseEntity<List<AddressBookDTO>> getAllContacts() {
        logger.info("GET request received for all contacts");
        return ResponseEntity.ok(addressBookService.getAllContacts());
    }

    /**
     * Retrieves a contact by its identifier.
     *
     * @param id contact identifier
     * @return HTTP 200 with the matching contact DTO
     */
    @GetMapping("/get/{id}")
    public ResponseEntity<AddressBookDTO> getContactById(@PathVariable int id) {
        logger.info("GET request received for contact ID: {}", id);
        return ResponseEntity.ok(addressBookService.getContactById(id));
    }

    /**
     * Creates a new contact.
     *
     * @param dto incoming contact payload
     * @return HTTP 201 with the created contact DTO
     */
    @PostMapping("/create")
    public ResponseEntity<AddressBookDTO> createContact(@RequestBody AddressBookDTO dto) {
        logger.info("POST request received to create contact");
        AddressBookDTO response = addressBookService.createContact(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Updates an existing contact.
     *
     * @param id contact identifier
     * @param dto updated contact payload
     * @return HTTP 200 with the updated contact DTO
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBookDTO> updateContact(
            @PathVariable int id,
            @RequestBody AddressBookDTO dto) {
        logger.info("PUT request received for contact ID: {}", id);
        return ResponseEntity.ok(addressBookService.updateContact(id, dto));
    }

    /**
     * Deletes a contact by its identifier.
     *
     * @param id contact identifier
     * @return HTTP 200 with a deletion confirmation message
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {
        logger.info("DELETE request received for contact ID: {}", id);
        return ResponseEntity.ok(addressBookService.deleteContact(id));
    }
}
