/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC1 (Introduce DTO and Model Layer)
 * Author: Deepanwitha
 * Description:
 *   Data Transfer Object for transferring contact details between clients and API layers.
 */

package com.addressbook.dto;

/**
 * DTO representing contact details exchanged via the REST API.
 */
public class AddressBookDTO {

    private String firstName;
    private String lastName;
    private String phoneNumber;

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    public AddressBookDTO() {
    }

    /**
     * Creates a contact DTO with basic contact details.
     *
     * @param firstName contact first name
     * @param lastName contact last name
     * @param phoneNumber contact phone number
     */
    public AddressBookDTO(String firstName, String lastName, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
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
