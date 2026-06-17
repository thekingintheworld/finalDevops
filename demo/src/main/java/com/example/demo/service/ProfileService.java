package com.example.demo.service;

import com.example.demo.model.Profile;
import com.example.demo.repository.ProfileRepository;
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
        if (existing == null) return null;

        existing.setFullName(profile.getFullName());
        existing.setEmail(profile.getEmail());
        existing.setPhone(profile.getPhone());
        existing.setDepartment(profile.getDepartment());
        existing.setTitle(profile.getTitle());
        existing.setBloodGroup(profile.getBloodGroup());
        existing.setDateOfBirth(profile.getDateOfBirth());
        existing.setExpiryDate(profile.getExpiryDate());
        existing.setPhotoFileName(profile.getPhotoFileName());
        existing.setPhotoContentType(profile.getPhotoContentType());
        existing.setType(profile.getType());
        existing.setBarcodeType(profile.getBarcodeType());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}