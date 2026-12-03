/*
 * Project Name: AddressBookApp
 * Use Case: Section 1 - UC1 (Create Address Book Spring Boot Application)
 * Author: Deepanwitha
 * Description:
 *   Entry point for the AddressBookApp Spring Boot REST service.
 *   Initializes the Spring IoC container, auto-configuration, component scanning,
 *   and embedded Apache Tomcat web server.
 */

package com.addressbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bootstraps the AddressBookApp Spring Boot application.
 */
@SpringBootApplication
public class AddressBookApplication {

    /**
     * Launches the Spring Boot application context and starts the embedded server.
     *
     * @param applicationArguments startup command-line arguments
     */
    public static void main(String[] applicationArguments) {
        SpringApplication.run(AddressBookApplication.class, applicationArguments);
    }
}
