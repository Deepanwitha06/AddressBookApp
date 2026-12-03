/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC2 (Introduce Service Layer)
 * Author: Deepanwitha
 * Description:
 *   Service implementation handling Address Book business logic before in-memory storage is added.
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.mapper.AddressBookMapper;
import com.addressbook.model.AddressBook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Default implementation of {@link AddressBookService}.
 */
@Service
public class AddressBookServiceImpl implements AddressBookService {

    private static final Logger logger = LoggerFactory.getLogger(AddressBookServiceImpl.class);

    // Temporary ID counter until in-memory storage is introduced in Section 2 UC3
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public List<AddressBookDTO> getAllContacts() {
        logger.info("Service: Fetching all contacts");
        return new ArrayList<>();
    }

    @Override
    public AddressBookDTO getContactById(int id) {
        logger.info("Service: Fetching contact with ID {}", id);
        AddressBook model = new AddressBook(id, "Sample", "Contact", "9876543210");
        return AddressBookMapper.toDTO(model);
    }

    @Override
    public AddressBookDTO createContact(AddressBookDTO dto) {
        logger.info("Service: Creating a contact");
        AddressBook model = AddressBookMapper.toModel(dto, idCounter.getAndIncrement());
        return AddressBookMapper.toDTO(model);
    }

    @Override
    public AddressBookDTO updateContact(int id, AddressBookDTO dto) {
        logger.info("Service: Updating contact with ID {}", id);
        AddressBook model = AddressBookMapper.toModel(dto, id);
        return AddressBookMapper.toDTO(model);
    }

    @Override
    public String deleteContact(int id) {
        logger.info("Service: Deleting contact with ID {}", id);
        return "DELETE request successful for ID: " + id;
    }
}
