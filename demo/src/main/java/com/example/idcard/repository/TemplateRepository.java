package com.example.idcard.repository;

import com.example.idcard.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemplateRepository
        extends JpaRepository<Template, Long> {
}