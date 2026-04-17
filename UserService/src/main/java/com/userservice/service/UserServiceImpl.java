package com.userservice.service;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.entity.User;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByUserId(request.getUserId())) {
            throw new IllegalArgumentException(
                    "A user with userId '" + request.getUserId() + "' already exists");
        }
        User saved = userRepository.save(
                new User(request.getUserId(), request.getRole(), request.getName(), request.getAddress()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = findOrThrow(id);

        // If the userId is being changed, ensure the new one is not taken by another record
        if (!user.getUserId().equals(request.getUserId())
                && userRepository.existsByUserId(request.getUserId())) {
            throw new IllegalArgumentException(
                    "A user with userId '" + request.getUserId() + "' already exists");
        }

        user.setUserId(request.getUserId());
        user.setRole(request.getRole());
        user.setName(request.getName());
        user.setAddress(request.getAddress());

        return toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        findOrThrow(id);   // validates existence before deletion
        userRepository.deleteById(id);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private User findOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUserId(),
                user.getRole(),
                user.getName(),
                user.getAddress());
    }
}
