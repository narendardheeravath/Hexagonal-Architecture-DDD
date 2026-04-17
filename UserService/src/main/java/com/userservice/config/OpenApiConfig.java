package com.userservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI userServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("UserService API")
                        .version("1.0.0")
                        .description("""
                                REST API for managing user records backed by an H2 in-memory database.

                                **Endpoints:**
                                - `POST   /api/users`           — Create a new user
                                - `GET    /api/users`           — Retrieve all users
                                - `GET    /api/users/{id}`      — Retrieve a user by numeric ID
                                - `GET    /api/users/search`    — Search users by name
                                - `PUT    /api/users/{id}`      — Update a user by numeric ID
                                - `DELETE /api/users/{id}`      — Delete a user by numeric ID

                                **H2 Console:** [/h2-console](/h2-console) — JDBC URL: `jdbc:h2:mem:userdb`
                                """)
                        .contact(new Contact()
                                .name("UserService Team"))
                        .license(new License()
                                .name("MIT")));
    }
}
