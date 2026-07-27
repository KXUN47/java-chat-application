package com.matlasystems.chat.common.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import org.junit.jupiter.api.Test;

class PasswordExceptionTest {

    @Test
    void shouldCreatePasswordExceptionWithMessage() {

        PasswordException exception =
                new PasswordException("Weak password");

        assertEquals(
                "Weak password",
                exception.getMessage());

    }

    @Test
    void shouldCreatePasswordExceptionWithCause() {

        RuntimeException cause =
                new RuntimeException("Encryption failed");

        PasswordException exception =
                new PasswordException(
                        "Weak password",
                        cause);

        assertEquals(
                "Weak password",
                exception.getMessage());

        assertEquals(
                cause,
                exception.getCause());

    }

    @Test
    void shouldExtendApplicationException() {

        PasswordException exception =
                new PasswordException("Error");

        assertInstanceOf(
                ApplicationException.class,
                exception);

    }

}