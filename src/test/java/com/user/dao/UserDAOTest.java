package com.user.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.user.model.User;

class UserDAOTest {

    private UserDAO userDAO;

    @BeforeEach
    void setUp() {
        // Initialize UserDAO before each test
        userDAO = new UserDAO();
    }

    @Test
    void testGetUserByUsername_ValidUser() {

        // Assuming user exists in database
        String testUsername = "testuser";

        User user = userDAO.getUserByUsername(testUsername);

        assertNotNull(user,
                "User should not be null.");

        assertEquals(testUsername,
                user.getUsername(),
                "Username should match.");
    }

    @Test
    void testGetUserByUsername_InvalidUser() {

        // Assuming user does not exist
        String testUsername = "nonexistentuser";

        User user = userDAO.getUserByUsername(testUsername);

        assertNull(user,
                "User should be null.");
    }

    @Test
    void testInsertUser() {

        // Create new user
        User user = new User(
                0,
                "newuser",
                "newuser@example.com",
                "USA",
                "password123"
        );

        // Insert user
        userDAO.insertUser(user);

        // Fetch inserted user
        User insertedUser =
                userDAO.getUserByUsername("newuser");

        // Verify insertion
        assertNotNull(insertedUser,
                "Inserted user should exist.");

        assertEquals("newuser",
                insertedUser.getUsername(),
                "Username should match.");

        assertEquals("newuser@example.com",
                insertedUser.getEmail(),
                "Email should match.");
    }

    @Test
    void testUpdateUser() {

        // Fetch existing user
        User user =
                userDAO.getUserByUsername("testuser");

        assertNotNull(user,
                "User should exist.");

        // Update details
        user.setEmail("newemail@example.com");
        user.setCountry("Canada");

        boolean isUpdated =
                userDAO.updateUser(user);

        // Verify update success
        assertTrue(isUpdated,
                "User should be updated.");

        // Fetch updated user
        User updatedUser =
                userDAO.getUserByUsername("testuser");

        // Validate updated fields
        assertEquals("newemail@example.com",
                updatedUser.getEmail(),
                "Email should be updated.");

        assertEquals("Canada",
                updatedUser.getCountry(),
                "Country should be updated.");
    }

    @Test
    void testDeleteUser() {

        // Create user for deletion
        User user = new User(
                0,
                "deleteuser",
                "deleteuser@example.com",
                "UK",
                "password123"
        );

        // Insert user
        userDAO.insertUser(user);

        // Fetch inserted user
        User insertedUser =
                userDAO.getUserByUsername("deleteuser");

        assertNotNull(insertedUser,
                "Inserted user should exist.");

        // Delete using actual ID
        boolean isDeleted =
                userDAO.deleteUser(insertedUser.getId());

        // Verify deletion
        assertTrue(isDeleted,
                "User should be deleted.");

        // Check user no longer exists
        User deletedUser =
                userDAO.getUserByUsername("deleteuser");

        assertNull(deletedUser,
                "Deleted user should not exist.");
    }
}
