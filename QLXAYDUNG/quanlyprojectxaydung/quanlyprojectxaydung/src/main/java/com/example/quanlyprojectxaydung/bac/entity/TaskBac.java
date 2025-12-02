package com.example.quanlyprojectxaydung.bac.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Data
@Entity
@Table(name = "task")
public class TaskBac {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_task")
    private int idTask;

    @Column(name = "name_task")
    private String nameTask;

    @Column(name = "description", length = 100)
    private String description;

    @Column(name = "start_date")
    private Date startDate;

    @Column(name = "end_date")
    private Date endDate;

    @Column(name = "progress", columnDefinition = "DECIMAL(5,2) COMMENT 'Tiến độ (%)'")
    private BigDecimal progress;

    // ======================
    // N task thuộc 1 phase
    // ======================
    @ManyToOne
    @JoinColumn(name = "phase_id")   // FK -> phase.id_phase
    private PhaseBac phase;
}
