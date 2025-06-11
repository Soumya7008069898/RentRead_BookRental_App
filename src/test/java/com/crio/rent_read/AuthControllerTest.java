package com.crio.rent_read;

import com.crio.rent_read.Controller.AuthController;
import com.crio.rent_read.DTO.RequestDTO.LoginDto;
import com.crio.rent_read.DTO.RequestDTO.UserRequestDto;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Service.AuthService;
//import com.crio.rent_read.Mapper.UserMapper;
import com.crio.rent_read.DTO.ResponseDTO.UserResponseDto;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class AuthControllerTest {
    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    public AuthControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser() {
        UserRequestDto request = new UserRequestDto("John", "Doe", "john@example.com", "pass", null);
        User user = User.builder().id(1L).firstname("John").lastname("Doe").email("john@example.com").build();

        when(authService.registerUser(request)).thenReturn(user);

        ResponseEntity<UserResponseDto> response = authController.registerUser(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("John", response.getBody().getFirstName());
    }

    @Test
    void testLoginUser() {
        LoginDto request = new LoginDto("john@example.com", "pass");
        User user = User.builder().id(1L).firstname("John").lastname("Doe").email("john@example.com").build();

        when(authService.loginUser(request)).thenReturn(user);

        ResponseEntity<UserResponseDto> response = authController.loginUser(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("john@example.com", response.getBody().getEmail());
    }
}
