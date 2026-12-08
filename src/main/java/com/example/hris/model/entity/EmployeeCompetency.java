package com.example.hris.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee_competencies", schema = "hris_sc")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class EmployeeCompetency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "competency_id")
    private Competency competency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 1)
    private Grade grade;

    @Column(name = "certificate_path")
    private String certificatePath;

    public enum Grade { A, B, C, D }
}