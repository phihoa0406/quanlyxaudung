package com.example.quanlyprojectxaydung.nam.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name = "Phase")
public class PhaseNam {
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

    // ======================================
    // Many Phase → thuộc về 1 Project
    // ======================================
    @ManyToOne
    @JoinColumn(name = "project_id")   // FK
//    @JsonIgnore
    private ProjectNam project;

    // ======================================
    // 1 Phase có nhiều Task
    // ======================================
    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TaskNam> tasks = new ArrayList<>();

}
