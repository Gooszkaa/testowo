package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void shouldReturnDummyUsername() {
        // Arrange (Przygotowanie)
        UserService userService = new UserService();

        // Act (Działanie)
        String result = userService.getUsernameById(1L);

        // Assert (Sprawdzenie)
        assertEquals("dummy", result);
    }
}