package com.AuthSystem.secureStream.service;

import com.AuthSystem.secureStream.dto.UserDTO;
import com.AuthSystem.secureStream.entity.Role;
import com.AuthSystem.secureStream.entity.User;
import com.AuthSystem.secureStream.repository.UserRepository;
import com.AuthSystem.secureStream.utils.UserMapper;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Data
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;   // add @RequiredArgsConstructor to the class


    @Transactional
    public void updateUserRole(String email, String roleName) {
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Role role;
        try {
            role = Role.valueOf(roleName.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role: " + roleName);
        }

        user.getRoles().clear();   // replaces all existing roles
        user.getRoles().add(role);
        user.setTokenVersion(user.getTokenVersion() + 1);   // invalidates old tokens
    }


    @Transactional()
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .toList();
    }


    @Transactional()
    public UserDTO getUserById(String id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
}
