package com.AuthSystem.secureStream.utils;

import com.AuthSystem.secureStream.dto.UserDTO;
import com.AuthSystem.secureStream.entity.User;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class UserMapper {

    public UserDTO toDto(User user) {
        if (user == null) return null;

        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.isAccountNonLocked(),
                true,   // accountNonExpired: not tracked on User
                true,   // credentialsNonExpired: not tracked on User
                user.isEnabled(),
                null,   // credentialsExpiryDate
                null,   // accountExpiryDate
                new HashSet<>(user.getRoles()),
                user.getCreatedAt(),
                user.getUpdatedAt());
    }

    // only client-editable fields; password and roles are set in the service
    public User toEntity(UserDTO dto) {
        if (dto == null) return null;

        return User.builder()
                .email(dto.getEmail())
                .build();
    }
}