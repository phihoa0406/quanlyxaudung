package com.example.quanlyprojectxaydung.nam.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "role")
public class RoleNam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_role")
    private int idRole;

    @Column(name = "name_role")
    private String nameRole;

    @ManyToMany(mappedBy = "listRoles")
    @JsonIgnoreProperties("listRoles")
    private List<UserNam> users;
}
