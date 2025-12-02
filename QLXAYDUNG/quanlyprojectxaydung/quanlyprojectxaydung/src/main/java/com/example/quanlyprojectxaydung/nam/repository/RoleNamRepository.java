package com.example.quanlyprojectxaydung.nam.repository;

import com.example.quanlyprojectxaydung.nam.entity.RoleNam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleNamRepository extends JpaRepository<RoleNam, Integer> {

    RoleNam findByNameRole(String nameRole);
}
