package org.example;

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public String welcome(Long id) {
        return "Welcome, " + userService.getUsernameById(id);
    }
}