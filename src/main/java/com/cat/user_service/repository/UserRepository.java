package com.cat.user_service.repository;

import com.cat.user_service.domain.User;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByCorreo(String correo);
}
