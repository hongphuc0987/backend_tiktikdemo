package com.example.demo.services;

import com.example.demo.requests.LoginRequest;
import com.example.demo.requests.RegisterRequest;
import com.example.demo.responses.LoginResponse;

public interface IUserService {
    void signUp(RegisterRequest request);
    void verify(Long userId, String token);
    LoginResponse signIn(LoginRequest request);
}
