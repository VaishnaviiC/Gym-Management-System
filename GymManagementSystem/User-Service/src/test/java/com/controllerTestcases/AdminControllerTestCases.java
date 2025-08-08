package com.controllerTestcases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.Controller.AdminController;
import com.Entity.User;
import com.Exception.UserException;
import com.Service.AdminService;



@ExtendWith(MockitoExtension.class)
public class AdminControllerTestCases {

    @Mock
    private AdminService adminService;

    @InjectMocks
    private AdminController adminController;

    private User user1;
    private User user2;

    @BeforeEach
    public void setup() {
        user1 = new User();
        user1.setUserId(1L);
        user2 = new User();
        user2.setUserId(2L);
    }

    @Test
    public void testGetAllTrainers() {
        List<User> mockTrainers = Arrays.asList(user1, user2);
        when(adminService.getAllTrainers()).thenReturn(mockTrainers);

        ResponseEntity<List<User>> response = adminController.getAllTrainers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(adminService, times(1)).getAllTrainers();
    }

//    @Test
//    public void testGetAllUsers() {
//        List<User> users = Arrays.asList(user1, user2);
//        Pageable pageable = PageRequest.of(0, 5, Sort.by("userId").ascending());
//        Page<User> userPage = new PageImpl<>(users);
//
//        when(adminService.getAllUsers(pageable)).thenReturn(userPage);
//
//        ResponseEntity<Page<User>> response = adminController.getAllUsers(0, 5, "userId", true);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(2, response.getBody().getContent().size());
//        verify(adminService, times(1)).getAllUsers(pageable);
//    }

    @Test
    public void testDeleteUser() throws UserException {
        when(adminService.deletebyId(1L)).thenReturn(user1);

        ResponseEntity<User> response = adminController.deleteUser(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1L, response.getBody().getUserId());
        verify(adminService, times(1)).deletebyId(1L);
    }
}

