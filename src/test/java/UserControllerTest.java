package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserControllerTest {

    @Test
    void shouldReturnWelcomeMessage() {
        // Arrange - tworzymy prawdziwy UserService
        UserService userService = new UserService();
        UserController userController = new UserController(userService);

        // Act - wywołujemy metodę
        String result = userController.welcome(1L);

        // Assert - sprawdzamy wynik
        assertEquals("Welcome, dummy", result);
    }

    @Test
    void shouldReturnWelcomeMessageForDifferentUser() {
        // Arrange
        UserService userService = new UserService();
        UserController userController = new UserController(userService);

        // Act
        String result = userController.welcome(999L);

        // Assert
        assertEquals("Welcome, dummy", result);
    }
}