/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (In-Memory Storage and Exception Handling)
 * Author: Deepanwitha
 * Description:
 *   Custom runtime exception thrown when a requested contact ID does not exist.
 */

package com.addressbook.exception;

/**
 * Exception indicating that a requested Address Book contact was not found.
 */
public class ContactNotFoundException extends RuntimeException {

    /**
     * Creates a new {@code ContactNotFoundException} with a descriptive message.
     *
     * @param message detail message explaining the missing contact
     */
    public ContactNotFoundException(String message) {
        super(message);
    }
}
