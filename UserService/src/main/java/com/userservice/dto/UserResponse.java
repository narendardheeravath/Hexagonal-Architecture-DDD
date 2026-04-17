package com.userservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "User details returned by the API")
public class UserResponse {

    @Schema(description = "Auto-generated numeric primary key", example = "1")
    private Long id;

    @Schema(description = "Unique identifier provided for the user", example = "USR-001")
    private String userId;

    @Schema(description = "Role assigned to the user", example = "ADMIN")
    private String role;

    @Schema(description = "Full name of the user", example = "Alice Johnson")
    private String name;

    @Schema(description = "Address of the user", example = "10 Downing St, London, UK")
    private String address;

    public UserResponse() {}

    public UserResponse(Long id, String userId, String role, String name, String address) {
        this.id = id;
        this.userId = userId;
        this.role = role;
        this.name = name;
        this.address = address;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
