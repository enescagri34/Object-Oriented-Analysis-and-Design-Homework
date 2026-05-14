package com.smartlogistics.service;

import com.smartlogistics.dto.request.LoginRequest;
import com.smartlogistics.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
