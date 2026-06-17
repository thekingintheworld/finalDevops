package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uuid;
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    private ProfileType type;

    private String fullName;
    private String department;
    private String title;
    private String email;
    private String phone;
    private String bloodGroup;

    private LocalDate dateOfBirth;
    private LocalDate issueDate;
    private LocalDate expiryDate;

    private String photoFileName;
    private String photoContentType;

    @ManyToOne
    private Template template;

    @Enumerated(EnumType.STRING)
    private BarcodeType barcodeType;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.uuid == null)
            this.uuid = java.util.UUID.randomUUID().toString();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}