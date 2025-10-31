package com.tunnelshare.repository;

import com.tunnelshare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // Add this method to check if an email already exists
    boolean existsByEmail(String email);
}
