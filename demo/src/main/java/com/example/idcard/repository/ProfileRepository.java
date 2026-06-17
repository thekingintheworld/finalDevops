package com.example.idcard.repository;

import com.example.idcard.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository
        extends JpaRepository<Profile, Long> {

    boolean existsByEmail(String email);
}