package com.personal.project.repository;

import com.personal.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
//entidad - tipo
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
