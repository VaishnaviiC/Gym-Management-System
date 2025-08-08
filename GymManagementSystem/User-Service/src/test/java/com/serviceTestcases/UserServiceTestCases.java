package com.serviceTestcases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import com.Dtos.RegisterDto;
import com.Entity.Role;
import com.Entity.User;
import com.Exception.UserException;
import com.Repository.UserRepo;
import com.Service.Email;
import com.Service.UserService;



@ExtendWith(MockitoExtension.class)
public class UserServiceTestCases {

    @Mock
    private UserRepo userRepo;

    @Mock
    private Email emailService;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
        user.setUserId(1L);
        user.setEmail("test@example.com");
        user.setUsername("testuser");
        user.setPassword("password");
        user.setRole(Role.MEMBER);
    }

    @Test
    public void testLoadUserByUsername_Success() {
        when(userRepo.findByEmail("test@example.com")).thenReturn(user);

        UserDetails userDetails = userService.loadUserByUsername("test@example.com");

        assertNotNull(userDetails);
        assertEquals("testuser", userDetails.getUsername());
    }

    @Test
    public void testLoadUserByUsername_Failure() {
        when(userRepo.findByEmail("unknown@example.com")).thenReturn(null);

        assertThrows(NullPointerException.class, () -> {
            userService.loadUserByUsername("unknown@example.com");
        });
    }

    @Test
    public void testFindUser() {
        when(userRepo.findByEmail("test@example.com")).thenReturn(user);

        User foundUser = userService.findUser("test@example.com");

        assertNotNull(foundUser);
        assertEquals("testuser", foundUser.getUsername());
    }

    @Test
    public void testRegisterUser_Success() throws UserException {
        RegisterDto registerDto = new RegisterDto();
        registerDto.setUsername("newuser");
        registerDto.setEmail("new@example.com");
        registerDto.setPassword("pass123");
        registerDto.setConfirmPassword("pass123");
        registerDto.setRole(Role.MEMBER);
        registerDto.setAge(25);
        registerDto.setGender("Male");
        registerDto.setPhoneNumber("1234567890");

        User savedUser = new User();
        savedUser.setUserId(2L);
        savedUser.setEmail("new@example.com");
        savedUser.setUsername("newuser");

        when(userRepo.save(any(User.class))).thenReturn(savedUser);

        User result = userService.registerUser(registerDto);

        assertNotNull(result);
        assertEquals("new@example.com", result.getEmail());
        verify(emailService, times(1)).email(anyString(), eq("new@example.com"), anyString(), anyString());
    }

    @Test
    public void testRegisterUser_PasswordMismatch() {
        RegisterDto registerDto = new RegisterDto();
        registerDto.setPassword("pass123");
        registerDto.setConfirmPassword("wrongpass");

        UserException exception = assertThrows(UserException.class, () -> {
            userService.registerUser(registerDto);
        });

        assertEquals("Failed to register Employee", exception.getMessage());
    }


    @Test
    public void testGetUserById() {
        when(userRepo.findByUserId(1L)).thenReturn(user);

        User result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
    }
}

