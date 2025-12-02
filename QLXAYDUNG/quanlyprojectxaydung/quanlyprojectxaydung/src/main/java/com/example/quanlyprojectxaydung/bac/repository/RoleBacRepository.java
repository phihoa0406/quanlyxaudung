package com.example.quanlyprojectxaydung.bac.repository;

import com.example.quanlyprojectxaydung.bac.entity.RoleBac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleBacRepository extends JpaRepository<RoleBac, Integer> {

    RoleBac findByNameRole(String nameRole);
}
