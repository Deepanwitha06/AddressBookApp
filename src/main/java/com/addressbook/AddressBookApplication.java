/*
 * Project Name: AddressBookApp
 * Author: Deepanwitha
 * Description: Base Spring Boot application entry point.
 */

package com.addressbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the AddressBookApp Spring Boot application.
 */
@SpringBootApplication
public class AddressBookApplication {

    /**
     * Bootstraps the Spring application context and embedded web server.
     *
     * @param applicationArguments command-line arguments passed at startup
     */
    public static void main(String[] applicationArguments) {
        SpringApplication.run(AddressBookApplication.class, applicationArguments);
    }
}
