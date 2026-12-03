/*
 * Project Name: AddressBookApp
 * Use Case: Section 1 - UC1 (Verify Spring Boot Context Initialization)
 * Author: Deepanwitha
 * Description:
 *   Integration smoke test ensuring the Spring Boot application context
 *   loads cleanly without configuration or bean-wiring failures.
 */

package com.addressbook;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verifies Spring Boot application context initialization.
 */
@SpringBootTest
class AddressbookApplicationTests {

    /**
     * Confirms that the Spring application context starts without errors.
     */
    @Test
    void verifyApplicationContextLoads() {
        // Passes when Spring initializes all configured beans without throwing exceptions.
    }
}
