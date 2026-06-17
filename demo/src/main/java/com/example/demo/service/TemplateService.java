package com.example.demo.service;

import com.example.demo.model.Template;
import com.example.demo.repository.TemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemplateService {

    private final TemplateRepository repository;

    public TemplateService(TemplateRepository repository) {
        this.repository = repository;
    }

    public List<Template> findAll() {
        return repository.findAll();
    }

    public Template findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Template create(Template template) {
        return repository.save(template);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}