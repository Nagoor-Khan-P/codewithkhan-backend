package com.codewithkhan.api.service;

import com.codewithkhan.api.payload.request.ProfileUpdateRequest;
import com.codewithkhan.api.payload.response.UserResponse;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {
    UserResponse getUserProfile(String username);

    UserResponse updateProfile(String username, ProfileUpdateRequest request, MultipartFile image);
}
