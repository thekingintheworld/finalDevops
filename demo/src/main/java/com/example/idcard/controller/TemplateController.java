package com.example.idcard.controller;

import com.example.idcard.model.Template;
import com.example.idcard.service.TemplateService;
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

    @PostMapping
    public Template create(@RequestBody Template template) {
        return service.save(template);
    }
}