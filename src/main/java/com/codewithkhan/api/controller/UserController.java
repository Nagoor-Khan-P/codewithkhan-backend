package com.codewithkhan.api.controller;

import com.codewithkhan.api.payload.request.ProfileUpdateRequest;
import com.codewithkhan.api.payload.response.UserResponse;
import com.codewithkhan.api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Get current logged-in user profile
    @GetMapping("/profile")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<UserResponse> getProfile(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(userService.getUserProfile(username));
    }

    // Update current logged-in user profile details (first name, last name, email) and/or profile image.
    @PutMapping("/profile")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<UserResponse> updateProfile(
            Authentication authentication,
            @RequestPart(value = "request", required = false) ProfileUpdateRequest request,
            @RequestPart(value = "image", required = false) MultipartFile image) {
        
        String username = authentication.getName();
        
        // If request is null, create an empty one to avoid NullPointerException in service if we are only updating image
        if (request == null) {
            request = new ProfileUpdateRequest();
        }
        
        UserResponse updatedProfile = userService.updateProfile(username, request, image);
        return ResponseEntity.ok(updatedProfile);
    }
}
