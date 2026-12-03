/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC2 (Introduce Service Layer)
 * Author: Deepanwitha
 * Description:
 *   Defines the service contract for managing Address Book contacts.
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;

import java.util.List;

/**
 * Service interface declaring contact management operations.
 */
public interface AddressBookService {

    /**
     * Retrieves all contacts.
     *
     * @return list of contact DTOs
     */
    List<AddressBookDTO> getAllContacts();

    /**
     * Retrieves a contact by its identifier.
     *
     * @param id contact identifier
     * @return matching contact DTO
     */
    AddressBookDTO getContactById(int id);

    /**
     * Creates a new contact.
     *
     * @param dto contact details to create
     * @return created contact DTO
     */
    AddressBookDTO createContact(AddressBookDTO dto);

    /**
     * Updates an existing contact by its identifier.
     *
     * @param id contact identifier
     * @param dto updated contact details
     * @return updated contact DTO
     */
    AddressBookDTO updateContact(int id, AddressBookDTO dto);

    /**
     * Deletes a contact by its identifier.
     *
     * @param id contact identifier
     * @return confirmation message
     */
    String deleteContact(int id);
}
