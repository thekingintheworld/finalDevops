package com.example.demo.controller;

import com.example.demo.model.Template;
import com.example.demo.service.TemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/templates")
public class TemplateController {

    private final TemplateService service;

    public TemplateController(TemplateService service) {
        this.service = service;
    }

    @GetMapping
    public List<Template> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Template getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Template create(@RequestBody Template template) {
        return service.create(template);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}