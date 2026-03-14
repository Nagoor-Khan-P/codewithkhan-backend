package com.codewithkhan.api.service;

import com.codewithkhan.api.payload.request.LoginRequest;
import com.codewithkhan.api.payload.request.SignupRequest;
import com.codewithkhan.api.payload.response.JwtResponse;
import com.codewithkhan.api.payload.response.MessageResponse;

public interface AuthService {
    JwtResponse authenticateUser(LoginRequest loginRequest);

    MessageResponse registerUser(SignupRequest signupRequest);
}
