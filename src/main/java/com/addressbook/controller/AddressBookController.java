/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC1 (Introduce DTO and Model Layer)
 * Author: Deepanwitha
 * Description:
 *   Handles REST requests using AddressBookDTO, AddressBook model, and AddressBookMapper.
 */

package com.addressbook.controller;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.mapper.AddressBookMapper;
import com.addressbook.model.AddressBook;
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

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * REST controller handling Address Book API requests with DTO/Model mapping.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private static final Logger logger = LoggerFactory.getLogger(AddressBookController.class);

    // Temporary ID counter until in-memory storage is introduced in Section 2 UC3
    private final AtomicInteger idCounter = new AtomicInteger(1);

    /**
     * Retrieves all contacts.
     *
     * @return HTTP 200 with an empty contact list (storage added in UC3)
     */
    @GetMapping({"", "/"})
    public ResponseEntity<List<AddressBookDTO>> getAllContacts() {
        logger.info("GET request received for all contacts");
        return ResponseEntity.ok(new ArrayList<>());
    }

    /**
     * Retrieves a contact by ID.
     *
     * @param id contact identifier
     * @return HTTP 200 with a sample mapped contact DTO
     */
    @GetMapping("/get/{id}")
    public ResponseEntity<AddressBookDTO> getContactById(@PathVariable int id) {
        logger.info("GET request received for contact ID: {}", id);
        AddressBook model = new AddressBook(id, "Sample", "Contact", "9876543210");
        return ResponseEntity.ok(AddressBookMapper.toDTO(model));
    }

    /**
     * Creates a contact using the incoming DTO.
     *
     * @param dto incoming contact payload
     * @return HTTP 201 with the mapped contact DTO
     */
    @PostMapping("/create")
    public ResponseEntity<AddressBookDTO> createContact(@RequestBody AddressBookDTO dto) {
        logger.info("POST request received to create contact");
        AddressBook model = AddressBookMapper.toModel(dto, idCounter.getAndIncrement());
        return ResponseEntity.status(HttpStatus.CREATED).body(AddressBookMapper.toDTO(model));
    }

    /**
     * Updates an existing contact by ID.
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
        AddressBook model = AddressBookMapper.toModel(dto, id);
        return ResponseEntity.ok(AddressBookMapper.toDTO(model));
    }

    /**
     * Deletes a contact by ID.
     *
     * @param id contact identifier
     * @return HTTP 200 with a confirmation message
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {
        logger.info("DELETE request received for contact ID: {}", id);
        return ResponseEntity.ok("DELETE request successful for ID: " + id);
    }
}
