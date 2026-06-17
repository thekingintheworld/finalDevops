package com.example.idcard.controller;

import com.example.idcard.model.Profile;
import com.example.idcard.service.ProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    private final ProfileService service;

    public ProfileController(ProfileService service) {
        this.service = service;
    }

    @GetMapping
    public List<Profile> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Profile create(@RequestBody Profile profile) {
        return service.save(profile);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}