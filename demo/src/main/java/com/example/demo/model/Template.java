package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String name;
    private String organizationName;

    @Builder.Default
    private String layout = "VERTICAL";

    @Builder.Default
    private String primaryColor = "#1d4ed8";

    @Builder.Default
    private String secondaryColor = "#e0e7ff";

    @Builder.Default
    private String textColor = "#111827";

    private String tagline;
}