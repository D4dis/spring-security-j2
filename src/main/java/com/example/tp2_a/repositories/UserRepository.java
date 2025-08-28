package com.example.tp2_a.repositories;

import com.example.tp2_a.models.UserApp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserApp, Integer> {
    Optional<UserApp> findByUsername(String username);

    boolean existsByUsername(String username);
}
