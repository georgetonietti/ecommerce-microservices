package com.dev.user_service.service;

import com.dev.user_service.DTO.CreateUserDTO;
import com.dev.user_service.DTO.ResponseUserAuthDTO;
import com.dev.user_service.DTO.ResponseUserDTO;
import com.dev.user_service.DTO.UpdateUserDTO;
import com.dev.user_service.entity.User;
import com.dev.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder;

    public ResponseUserDTO createUser(CreateUserDTO userDTO) {
        User user = User.builder()
                .name(userDTO.name())
                .email(userDTO.email())
                .password(passwordEncoder.encode(userDTO.password()))
                .build();

        userRepository.save(user);

        return mapToResponseUserDTO(user);
    }

    public ResponseUserDTO getUserById(UUID id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return mapToResponseUserDTO(user);
    }

    public ResponseUserAuthDTO getUserByEmail(String email) {
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        return new ResponseUserAuthDTO(user.getEmail(), user.getPassword());
    }

    public List<ResponseUserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new RuntimeException("No users found");
        }

        return users.stream()
                .map(this::mapToResponseUserDTO)
                .toList();
    }

    public ResponseUserDTO updateUser(UUID id, UpdateUserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if(!userDTO.name().isEmpty() && !userDTO.name().isBlank()) {
            user.setName(userDTO.name());
        }

        if (!userDTO.email().isEmpty() && !userDTO.email().isBlank()) {
            user.setEmail(userDTO.email());
        }

        User updatedUser = userRepository.save(user);
        return mapToResponseUserDTO(updatedUser);
    }

    public void deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        userRepository.delete(user);
    }

    private ResponseUserDTO mapToResponseUserDTO(User user) {
        return new ResponseUserDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
