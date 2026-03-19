package com.krishiai.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krishiai.auth.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
}