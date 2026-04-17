package com.userservice.service;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;

import java.util.List;

public interface UserService {

    /** Create and persist a new user. Throws IllegalArgumentException if userId already exists. */
    UserResponse createUser(UserRequest request);

    /** Retrieve a user by its auto-generated numeric ID. Throws UserNotFoundException if absent. */
    UserResponse getUserById(Long id);

    /** Retrieve all users whose name contains the given search string (case-insensitive). */
    List<UserResponse> getUsersByName(String name);

    /** Retrieve all users. */
    List<UserResponse> getAllUsers();

    /** Update an existing user identified by its numeric ID. Throws UserNotFoundException if absent. */
    UserResponse updateUser(Long id, UserRequest request);

    /** Delete a user by its numeric ID. Throws UserNotFoundException if absent. */
    void deleteUser(Long id);
}
