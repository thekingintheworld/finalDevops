package com.example.idcard.service;

import com.example.idcard.model.Profile;
import com.example.idcard.repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository repository;

    public ProfileService(ProfileRepository repository) {
        this.repository = repository;
    }

    public List<Profile> findAll() {
        return repository.findAll();
    }

    public Profile findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Profile create(Profile profile) {
        return repository.save(profile);
    }

    public Profile update(Long id, Profile profile) {

        Profile existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setEmail(profile.getEmail());
        existing.setPhone(profile.getPhone());
        existing.setProfileType(profile.getProfileType());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public boolean exists(String email) {
        return repository.existsByEmail(email);
    }
}