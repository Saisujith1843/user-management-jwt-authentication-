package com.sujith.springWeb.repository;

import com.sujith.springWeb.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
}
