package com.crio.rent_read.Service;

import com.crio.rent_read.DTO.RequestDTO.LoginDto;
import com.crio.rent_read.DTO.RequestDTO.UserRequestDto;
import com.crio.rent_read.Entity.Enum.Role;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Repository.UserRepository;
import com.crio.rent_read.Service.Implementation.AuthServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
//Auth service implementation testing
public class AuthServiceImplTest {
    //injecting the mock of actual service and mocking the necessary services
    @InjectMocks
    private AuthServiceImpl authService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    //test to check for user registration when role is null
    @Test
    void testRegisterUser_DefaultRoleIsUser_WhenRoleIsNull() {
        // Arrange the data for dto
        UserRequestDto request = new UserRequestDto();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john@example.com");
        request.setPassword("pass123");
        //mock the encoding of password
        when(passwordEncoder.encode("pass123")).thenReturn("encodedPass");

        User savedUser = User.builder()
                .firstname("John")
                .lastname("Doe")
                .email("john@example.com")
                .password("encodedPass")
                .role(Role.USER)
                .build();
        // saving the mocked data to return the user mock
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // calling the method to register
        User result = authService.registerUser(request);

        // Assertions
        assertNotNull(result);
        assertEquals("John", result.getFirstname());
        assertEquals(Role.USER, result.getRole());
        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode("pass123");
    }

    // @Test
    // void testRegisterUser_EmailAlreadyExists_ThrowsException() {
    //     UserRequestDto request = new UserRequestDto();
    //     request.setFirstName("Jane");
    //     request.setLastName("Doe");
    //     request.setEmail("jane@example.com");
    //     request.setPassword("password");

    //     when(userRepository.existsByEmail("jane@example.com")).thenReturn(true);

    //     IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
    //         authService.registerUser(request);
    //     });

    //     assertEquals("User with email already exists: jane@example.com", exception.getMessage());
    //     verify(userRepository, never()).save(any(User.class));
    // }

    //test for successful login
    @Test
    void testLoginUser_SuccessfulLogin() {
        // Arrange the request data
        LoginDto loginRequest = new LoginDto();
        loginRequest.setEmail("john@example.com");
        loginRequest.setPassword("pass123");

        User user = User.builder()
                .firstname("John")
                .lastname("Doe")
                .email("john@example.com")
                .password("encodedPass")
                .role(Role.USER)
                .build();

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));

        // calling the service method for login
        User result = authService.loginUser(loginRequest);

        // Assert
        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());

        verify(authenticationManager).authenticate(
                new UsernamePasswordAuthenticationToken("john@example.com", "pass123"));
        verify(userRepository).findByEmail("john@example.com");
    }
    //test for usernotfound in repository
    @Test
    void testLoginUser_UserNotFound_ThrowsException() {
        // Arrange
        LoginDto loginRequest = new LoginDto();
        loginRequest.setEmail("notfound@example.com");
        loginRequest.setPassword("wrongpass");

        when(userRepository.findByEmail("notfound@example.com")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UsernameNotFoundException.class, () -> {
            authService.loginUser(loginRequest);
        });

        verify(authenticationManager).authenticate(
                new UsernamePasswordAuthenticationToken("notfound@example.com", "wrongpass"));
        verify(userRepository).findByEmail("notfound@example.com");
    }
}
