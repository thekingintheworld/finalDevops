package com.example.idcard.repository;

import com.example.idcard.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

    boolean existsByEmail(String email);

    Optional<Profile> findByEmail(String email);

    List<Profile> findByFirstNameContaining(String keyword);
}