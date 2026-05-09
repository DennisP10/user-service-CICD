package com.cat.user_service.service;

import com.cat.user_service.domain.User;
import com.cat.user_service.dto.UserRegistrationRequest;
import com.cat.user_service.dto.UserResponse;
import com.cat.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {
        if (userRepository.findByCorreo(request.getCorreo()).isPresent()) {
            throw new com.cat.user_service.exceptions.UserAlreadyExistsException("usuario existente");
        }

        User user = new User();
        user.setNombre(request.getNombre());
        user.setApellido(request.getApellido());
        user.setDireccion(request.getDireccion());
        user.setTelefono(request.getTelefono());
        user.setCorreo(request.getCorreo());

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setNombre(savedUser.getNombre());
        response.setApellido(savedUser.getApellido());
        response.setDireccion(savedUser.getDireccion());
        response.setTelefono(savedUser.getTelefono());
        response.setCorreo(savedUser.getCorreo());

        return response;
    }
}
