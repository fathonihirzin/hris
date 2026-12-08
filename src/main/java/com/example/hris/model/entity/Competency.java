package com.example.hris.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "competencies", schema = "hris_sc")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Competency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
}