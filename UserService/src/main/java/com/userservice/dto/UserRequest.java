package com.userservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for creating or updating a user")
public class UserRequest {

    @NotBlank(message = "userId is required")
    @Size(max = 50, message = "userId must not exceed 50 characters")
    @Schema(description = "Unique identifier provided for the user", example = "USR-001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userId;

    @NotBlank(message = "role is required")
    @Size(max = 50, message = "role must not exceed 50 characters")
    @Schema(description = "Role assigned to the user", example = "ADMIN", requiredMode = Schema.RequiredMode.REQUIRED)
    private String role;

    @NotBlank(message = "name is required")
    @Size(max = 100, message = "name must not exceed 100 characters")
    @Schema(description = "Full name of the user", example = "Alice Johnson", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Size(max = 255, message = "address must not exceed 255 characters")
    @Schema(description = "Address of the user", example = "10 Downing St, London, UK")
    private String address;

    public UserRequest() {}

    public UserRequest(String userId, String role, String name, String address) {
        this.userId = userId;
        this.role = role;
        this.name = name;
        this.address = address;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
