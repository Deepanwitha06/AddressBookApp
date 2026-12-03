/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC1 (Introduce DTO and Model Layer)
 * Author: Deepanwitha
 * Description:
 *   Utility mapper converting between AddressBookDTO and AddressBook domain models.
 */

package com.addressbook.mapper;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;

/**
 * Maps between {@link AddressBookDTO} and {@link AddressBook}.
 */
public final class AddressBookMapper {

    private AddressBookMapper() {
        // Utility class
    }

    /**
     * Converts a DTO and identifier into an {@link AddressBook} model.
     *
     * @param dto incoming contact DTO
     * @param id contact identifier to assign
     * @return mapped domain model
     */
    public static AddressBook toModel(AddressBookDTO dto, int id) {
        return new AddressBook(
                id,
                dto.getFirstName(),
                dto.getLastName(),
                dto.getPhoneNumber()
        );
    }

    /**
     * Converts an {@link AddressBook} domain model into an {@link AddressBookDTO}.
     *
     * @param model domain model instance
     * @return mapped contact DTO
     */
    public static AddressBookDTO toDTO(AddressBook model) {
        return new AddressBookDTO(
                model.getFirstName(),
                model.getLastName(),
                model.getPhoneNumber()
        );
    }
}
