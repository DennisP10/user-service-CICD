package com.cat.user_service.service;

import com.cat.user_service.dto.UserRegistrationRequest;
import com.cat.user_service.dto.UserResponse;

public interface UserService {
    UserResponse registerUser(UserRegistrationRequest request);
}
