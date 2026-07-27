package com.matlasystems.chat.common.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class BusinessExceptionTest {

    @Test
    void shouldCreateBusinessException() {

        BusinessException exception =
                new BusinessException("Business rule violated.");

        assertNotNull(exception);

        assertEquals(
                "Business rule violated.",
                exception.getMessage());

    }

    @Test
    void shouldExtendApplicationException() {

        BusinessException exception =
                new BusinessException("Error");

        assertTrue(
                exception instanceof ApplicationException);

    }

    @Test
    void shouldExtendRuntimeException() {

        BusinessException exception =
                new BusinessException("Error");

        assertTrue(
                exception instanceof RuntimeException);

    }

    @Test
    void shouldNotHaveCauseWhenNotProvided() {

        BusinessException exception =
                new BusinessException("Error");

        assertNull(
                exception.getCause());

    }

}