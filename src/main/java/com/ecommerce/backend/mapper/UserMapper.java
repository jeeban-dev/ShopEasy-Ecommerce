package com.ecommerce.backend.mapper;

import com.ecommerce.backend.dto.AuthDto;
import com.ecommerce.backend.entity.User;

public class UserMapper {

    // ========================
    // RegisterRequest → User Entity
    // ========================
    public static User toEntity(AuthDto.RegisterRequest request) {

        if (request == null) {
            return null;
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); 
        // ⚠ Password encoding MUST be done in service layer

        return user;
    }

    // ========================
    // User Entity → AuthResponse
    // ========================
    public static AuthDto.AuthResponse toAuthResponse(User user, String token) {

        if (user == null) {
            return null;
        }

        return new AuthDto.AuthResponse(
                token,
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole() != null ? user.getRole().name() : null
        );
    }
}
