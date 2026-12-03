/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC1 (Introduce DTO and Model Layer)
 * Author: Deepanwitha
 * Description:
 *   Domain model representing an Address Book contact record.
 */

package com.addressbook.model;

/**
 * Internal domain model representing a contact in the Address Book.
 */
public class AddressBook {

    private int id;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    /**
     * Default no-argument constructor.
     */
    public AddressBook() {
    }

    /**
     * Creates a contact model with all fields populated.
     *
     * @param id unique contact identifier
     * @param firstName contact first name
     * @param lastName contact last name
     * @param phoneNumber contact phone number
     */
    public AddressBook(int id, String firstName, String lastName, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
