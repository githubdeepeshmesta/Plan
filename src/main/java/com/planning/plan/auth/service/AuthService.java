package com.planning.plan.auth.service;

import com.planning.plan.auth.dto.AuthResponse;
import com.planning.plan.auth.dto.LoginRequest;
import com.planning.plan.auth.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}

