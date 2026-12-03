/*
 * Project Name: AddressBookApp
 * Author: Deepanwitha
 * Description: Verifies that the Spring Boot application context initializes cleanly.
 */

package com.addressbook;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Integration smoke test for Spring application context loading.
 */
@SpringBootTest
class AddressbookApplicationTests {

    /**
     * Ensures the Spring application context starts without configuration errors.
     */
    @Test
    void verifyApplicationContextLoads() {
        // Context startup succeeds if no exceptions are thrown during Spring initialization.
    }
}
