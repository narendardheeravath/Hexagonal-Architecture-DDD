package com.userservice.controller;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "Create, retrieve, update and delete user records stored in H2 in-memory database")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    @PostMapping
    @Operation(
            summary = "Create a new user",
            description = "Insert a new user record with userId, role, name and address. The userId must be unique.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User created successfully",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "400", description = "Validation error — missing or invalid fields",
                    content = @Content),
            @ApiResponse(responseCode = "409", description = "A user with the given userId already exists",
                    content = @Content)
    })
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }

    // ── READ by ID ────────────────────────────────────────────────────────────

    @GetMapping("/{id}")
    @Operation(
            summary = "Get user by numeric ID",
            description = "Retrieve a single user record by its auto-generated numeric primary key.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "404", description = "No user found for the given ID",
                    content = @Content)
    })
    public ResponseEntity<UserResponse> getUserById(
            @Parameter(description = "Auto-generated numeric primary key", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // ── READ by Name ──────────────────────────────────────────────────────────

    @GetMapping("/search")
    @Operation(
            summary = "Search users by name",
            description = "Retrieve all users whose name contains the given search string (case-insensitive, partial match supported).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of matching users (may be empty)")
    })
    public ResponseEntity<List<UserResponse>> getUsersByName(
            @Parameter(description = "Full or partial name to search for", example = "Alice")
            @RequestParam String name) {
        return ResponseEntity.ok(userService.getUsersByName(name));
    }

    // ── READ all ──────────────────────────────────────────────────────────────

    @GetMapping
    @Operation(
            summary = "Get all users",
            description = "Retrieve every user record currently stored in the database.")
    @ApiResponse(responseCode = "200", description = "Full list of users (may be empty)")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    @Operation(
            summary = "Update user by numeric ID",
            description = "Replace all fields of an existing user record identified by its numeric primary key.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User updated successfully",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "400", description = "Validation error — missing or invalid fields",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "No user found for the given ID",
                    content = @Content),
            @ApiResponse(responseCode = "409", description = "The new userId conflicts with an existing record",
                    content = @Content)
    })
    public ResponseEntity<UserResponse> updateUser(
            @Parameter(description = "Auto-generated numeric primary key", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete user by numeric ID",
            description = "Permanently remove a user record identified by its numeric primary key.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "User deleted — no content returned"),
            @ApiResponse(responseCode = "404", description = "No user found for the given ID",
                    content = @Content)
    })
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "Auto-generated numeric primary key", example = "1")
            @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
