package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

class AuthServiceTest {

    @Mock
    private UserRepository repo;

    @InjectMocks
    private AuthService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void testRegisterSuccess() {
        RegisterRequest req = new RegisterRequest();
        req.setMobile("1234567890");
        req.setPassword("pass");
        req.setRole("USER");

        when(repo.existsByMobileAndRole("1234567890", "USER"))
                .thenReturn(false);

        String result = service.register(req);

        assertEquals("User registered successfully", result);
        verify(repo).save(any(User.class));
    }

   
    @Test
    void testRegisterAlreadyExists() {
        RegisterRequest req = new RegisterRequest();
        req.setMobile("1234567890");
        req.setPassword("pass");
        req.setRole("USER");

        when(repo.existsByMobileAndRole("1234567890", "USER"))
                .thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.register(req));

        assertEquals("User already registered with this role", ex.getMessage());
    }

   
    @Test
    void testLoginSuccess() {
        LoginRequest req = new LoginRequest();
        req.setMobile("123");
        req.setPassword("pass");
        req.setRole("USER");

        User user = new User();
        user.setMobile("123");
        user.setPassword("pass");
        user.setRole("USER");

        when(repo.findByMobileAndRole("123", "USER"))
                .thenReturn(Optional.of(user));

        String token = service.login(req);

        assertNotNull(token);
    }

   
    @Test
    void testLoginUserNotFound() {
        LoginRequest req = new LoginRequest();
        req.setMobile("123");
        req.setRole("USER");

        when(repo.findByMobileAndRole("123", "USER"))
                .thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.login(req));

        assertEquals("User Not Found", ex.getMessage());
    }

    
    @Test
    void testLoginInvalidPassword() {
        LoginRequest req = new LoginRequest();
        req.setMobile("123");
        req.setPassword("wrong");
        req.setRole("USER");

        User user = new User();
        user.setMobile("123");
        user.setPassword("correct");
        user.setRole("USER");

        when(repo.findByMobileAndRole("123", "USER"))
                .thenReturn(Optional.of(user));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.login(req));

        assertEquals("Invalid password", ex.getMessage());
    }
}