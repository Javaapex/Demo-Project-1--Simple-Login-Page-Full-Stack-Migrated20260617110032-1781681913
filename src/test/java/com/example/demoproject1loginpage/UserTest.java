package com.example.demoproject1loginpage;

import com.example.demoproject1loginpage.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetId() {
        // Test happy path
        user.setId(1L);
        assertEquals(1L, user.getId());

        // Test null input
        user.setId(null);
        assertThrows(NullPointerException.class, user::getId);

        // Test edge case
        user.setId(Long.MAX_VALUE);
        assertEquals(Long.MAX_VALUE, user.getId());
    }

    @Test
    public void testGetUsername() {
        // Test happy path
        user.setUsername("testUser");
        assertEquals("testUser", user.getUsername());

        // Test null input
        user.setUsername(null);
        assertThrows(NullPointerException.class, user::getUsername);

        // Test edge case
        user.setUsername("veryLongUsernameThatExceedsMaxLength");
        assertEquals("veryLongUsernameThatExceedsMaxLength", user.getUsername());
    }

    @Test
    public void testGetPassword() {
        // Test happy path
        user.setPassword("testPassword");
        assertEquals("testPassword", user.getPassword());

        // Test null input
        user.setPassword(null);
        assertThrows(NullPointerException.class, user::getPassword);

        // Test edge case
        user.setPassword("veryLongPasswordThatExceedsMaxLength");
        assertEquals("veryLongPasswordThatExceedsMaxLength", user.getPassword());
    }
}