/*
 * Project Name: AddressBookApp
 * Use Case: Section 1 - UC2 (Create REST Controller)
 * Author: Deepanwitha
 * Description:
 *   Exposes REST endpoints for AddressBook CRUD operations using HTTP GET,
 *   POST, PUT, and DELETE methods with ResponseEntity and SLF4J logging.
 */

package com.addressbook.controller;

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

import java.util.Map;

/**
 * REST controller handling Address Book API requests.
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private static final Logger logger = LoggerFactory.getLogger(AddressBookController.class);

    /**
     * Retrieves all contacts.
     *
     * @return HTTP 200 response confirming the GET request
     */
    @GetMapping({"", "/"})
    public ResponseEntity<Map<String, Object>> getAllContacts() {
        logger.info("GET request received to fetch all contacts");
        return ResponseEntity.ok(Map.of("message", "GET Request Successful"));
    }

    /**
     * Retrieves a contact by its identifier.
     *
     * @param id contact identifier
     * @return HTTP 200 response containing the requested contact identifier
     */
    @GetMapping("/get/{id}")
    public ResponseEntity<Map<String, Object>> getContactById(@PathVariable int id) {
        logger.info("GET request received for contact ID: {}", id);
        return ResponseEntity.ok(Map.of(
                "message", "GET Contact Successful",
                "id", id
        ));
    }

    /**
     * Creates a new contact from the request payload.
     *
     * @param contact request body containing contact fields
     * @return HTTP 201 response echoing the created contact payload
     */
    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createContact(@RequestBody Map<String, Object> contact) {
        logger.info("POST request received to create contact");
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "POST Request Successful",
                "contact", contact
        ));
    }

    /**
     * Updates an existing contact for the given identifier.
     *
     * @param id contact identifier
     * @param contact updated contact fields
     * @return HTTP 200 response with the updated contact payload
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateContact(
            @PathVariable int id,
            @RequestBody Map<String, Object> contact) {
        logger.info("PUT request received for contact ID: {}", id);
        return ResponseEntity.ok(Map.of(
                "message", "PUT Request Successful",
                "id", id,
                "updatedContact", contact
        ));
    }

    /**
     * Deletes a contact by its identifier.
     *
     * @param id contact identifier
     * @return HTTP 200 response confirming the delete request
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteContact(@PathVariable int id) {
        logger.info("DELETE request received for contact ID: {}", id);
        return ResponseEntity.ok(Map.of(
                "message", "DELETE Request Successful",
                "id", id
        ));
    }
}
