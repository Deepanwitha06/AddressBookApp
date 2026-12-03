/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (In-Memory Storage and Exception Handling)
 * Author: Deepanwitha
 * Description:
 *   Service implementation managing Address Book contacts using an in-memory List.
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.exception.ContactNotFoundException;
import com.addressbook.mapper.AddressBookMapper;
import com.addressbook.model.AddressBook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory implementation of {@link AddressBookService}.
 */
@Service
public class AddressBookServiceImpl implements AddressBookService {

    private static final Logger logger = LoggerFactory.getLogger(AddressBookServiceImpl.class);

    private final List<AddressBook> contacts = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public synchronized List<AddressBookDTO> getAllContacts() {
        logger.info("Fetching all contacts");
        return contacts.stream()
                .map(AddressBookMapper::toDTO)
                .toList();
    }

    @Override
    public synchronized AddressBookDTO getContactById(int id) {
        logger.info("Fetching contact with ID: {}", id);
        AddressBook contact = findContactById(id);
        return AddressBookMapper.toDTO(contact);
    }

    @Override
    public synchronized AddressBookDTO createContact(AddressBookDTO dto) {
        logger.info("Creating a new contact");
        AddressBook contact = AddressBookMapper.toModel(dto, idCounter.getAndIncrement());
        contacts.add(contact);
        logger.info("Contact created with ID: {}", contact.getId());
        return AddressBookMapper.toDTO(contact);
    }

    @Override
    public synchronized AddressBookDTO updateContact(int id, AddressBookDTO dto) {
        logger.info("Updating contact with ID: {}", id);
        AddressBook existingContact = findContactById(id);
        existingContact.setFirstName(dto.getFirstName());
        existingContact.setLastName(dto.getLastName());
        existingContact.setPhoneNumber(dto.getPhoneNumber());
        return AddressBookMapper.toDTO(existingContact);
    }

    @Override
    public synchronized String deleteContact(int id) {
        logger.info("Deleting contact with ID: {}", id);
        AddressBook contact = findContactById(id);
        contacts.remove(contact);
        return "Contact deleted successfully with ID: " + id;
    }

    private AddressBook findContactById(int id) {
        return contacts.stream()
                .filter(contact -> contact.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ContactNotFoundException("Contact not found with ID: " + id));
    }
}
