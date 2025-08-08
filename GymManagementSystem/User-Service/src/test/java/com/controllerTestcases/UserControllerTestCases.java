package com.controllerTestcases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

import com.Controller.UserController;
import com.Dtos.RegisterDto;
import com.Dtos.UserDto;
import com.Entity.Role;
import com.Entity.User;
import com.Exception.UserException;
import com.Service.UserService;
import com.jwt.JwtService;



@ExtendWith(MockitoExtension.class)
public class UserControllerTestCases {

    @Mock
    private UserService userService;

    @Mock
    private AuthenticationManager authManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private Environment environment;

    @InjectMocks
    private UserController userController;

    private User user;
    private UserDto userDto;

    @BeforeEach
    public void setup() {
        user = new User();
        user.setUserId(1L);
        user.setEmail("test@example.com");
        user.setPassword("password");
        user.setRole(Role.MEMBER);

        userDto = new UserDto();
        userDto.setEmail("test@example.com");
        userDto.setPassword("password");
    }

    @Test
    public void testLoginUser_Success() throws UserException {
        Authentication auth = mock(Authentication.class);
        when(auth.isAuthenticated()).thenReturn(true);
        when(authManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(auth);
        when(userService.findUser(userDto.getEmail())).thenReturn(user);
        when(jwtService.tokenGenerator(anyString())).thenReturn("mockedToken");

        ResponseEntity<Map<String, String>> response = userController.loginUser(userDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("mockedToken", response.getBody().get("token"));
        assertEquals("MEMBER", response.getBody().get("Role"));
        assertEquals("1", response.getBody().get("userId"));
    }

    @Test
    public void testLoginUser_Failure() {
        when(authManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
            .thenThrow(new AuthenticationException("Bad credentials") {});

        UserException exception = assertThrows(UserException.class, () -> {
            userController.loginUser(userDto);
        });

        assertEquals("Email or Password is invalid", exception.getMessage());
    }

    @Test
    public void testRegisterUser() throws UserException {
        RegisterDto registerDto = new RegisterDto();
        when(userService.registerUser(registerDto)).thenReturn(user);

        ResponseEntity<User> response = userController.registerUser(registerDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user.getUserId(), response.getBody().getUserId());
    }

    @Test
    public void testGetByUserId() {
        when(environment.getProperty("local.server.port")).thenReturn("8080");
        when(userService.getUserById(1L)).thenReturn(user);

        ResponseEntity<User> response = userController.getByUserId(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1L, response.getBody().getUserId());
    }
}

