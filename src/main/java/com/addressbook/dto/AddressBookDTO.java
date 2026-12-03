/*
 * Project Name: AddressBookApp
 * Use Case: Section 2 - UC3 (In-Memory Storage and Exception Handling)
 * Author: Deepanwitha
 * Description:
 *   Data Transfer Object for transferring contact ID and details between API layers.
 */

package com.addressbook.dto;

/**
 * DTO representing contact details and identifier exchanged via the REST API.
 */
public class AddressBookDTO {

    private int id;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    public AddressBookDTO() {
    }

    /**
     * Creates a contact DTO with contact details.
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
