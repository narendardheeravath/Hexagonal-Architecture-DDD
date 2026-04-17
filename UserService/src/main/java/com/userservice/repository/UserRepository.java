package com.userservice.repository;

import com.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /** Find a user by the business-level userId field (case-sensitive). */
    Optional<User> findByUserId(String userId);

    /** Find all users whose name contains the search term (case-insensitive). */
    List<User> findByNameContainingIgnoreCase(String name);

    /** Check existence by the business-level userId field. */
    boolean existsByUserId(String userId);
}
