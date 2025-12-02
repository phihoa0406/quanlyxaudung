package com.example.quanlyprojectxaydung.bac.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name = "project")
public class ProjectBac {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_project")
    private int idProject;

    @Column(name = "project_name")
    private String projectName;

    @Column(name = "location")
    private String location;

    @Column(name = "start_date")
    private Date startDate;

    @Column(name = "end_date")
    private Date endDate;

    @Column(name = "status")
    private boolean status;

    @Column(name = "budget", columnDefinition = "DECIMAL(15,2) COMMENT 'Ngân sách (VND)'")
    private BigDecimal budget;

    // ======================
    // 1 Project -> nhiều Phase
    // ======================
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PhaseBac> phases = new ArrayList<>();

}
