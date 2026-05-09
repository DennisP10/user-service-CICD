package com.cat.user_service.service;

import com.cat.user_service.domain.User;
import com.cat.user_service.dto.UserRegistrationRequest;
import com.cat.user_service.dto.UserResponse;
import com.cat.user_service.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private UserRegistrationRequest request;

    @BeforeEach
    void setUp() {
        request = new UserRegistrationRequest();
        request.setNombre("Test");
        request.setApellido("User");
        request.setDireccion("123 Test St");
        request.setTelefono("1234567890");
        request.setCorreo("test@example.com");
    }

    @Test
    void testRegisterUser_Success() {
        User mockUser = new User();
        mockUser.setId(UUID.randomUUID());
        mockUser.setNombre(request.getNombre());
        mockUser.setApellido(request.getApellido());
        mockUser.setDireccion(request.getDireccion());
        mockUser.setTelefono(request.getTelefono());
        mockUser.setCorreo(request.getCorreo());

        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        UserResponse response = userService.registerUser(request);

        assertNotNull(response.getId());
        assertEquals(request.getNombre(), response.getNombre());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegisterUser_DuplicateEmail() {
        when(userRepository.findByCorreo(request.getCorreo())).thenReturn(java.util.Optional.of(new User()));

        assertThrows(com.cat.user_service.exceptions.UserAlreadyExistsException.class, () -> userService.registerUser(request));

        verify(userRepository, never()).save(any(User.class));
    }
}
