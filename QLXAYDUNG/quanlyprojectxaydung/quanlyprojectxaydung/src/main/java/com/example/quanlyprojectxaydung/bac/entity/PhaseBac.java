package com.example.quanlyprojectxaydung.bac.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name = "phase")
public class PhaseBac {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_phase")
    private int idPhase;

    @Column(name = "phase_name")
    private String phaseName;

    @Column(name = "start_date")
    private Date startDate;

    @Column(name = "end_date")
    private Date endDate;

    @Column(name = "status")
    private String status;

    // ======================
    // N phase thuộc 1 project
    // ======================
    @ManyToOne
    @JoinColumn(name = "project_id")  // FK -> project.id_project
//    @JsonIgnore
    private ProjectBac project;

    // ======================
    // 1 phase -> nhiều task
    // ======================
    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TaskBac> tasks = new ArrayList<>();
}
