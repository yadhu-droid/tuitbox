package com.tuit.tuitbox.service;

import com.tuit.tuitbox.dto.LoginRequest;
import com.tuit.tuitbox.dto.LoginResponse;
import com.tuit.tuitbox.dto.RegisterRequest;

public interface AuthService {

    LoginResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
