package com.example.quanlyprojectxaydung.bac.repository;

import com.example.quanlyprojectxaydung.bac.entity.UserBac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserBacRepository extends JpaRepository<UserBac, Integer> {

    boolean existsByUsername(String username);

    UserBac findByUsername(String username);

    @Query(value = "SELECT * FROM user WHERE id_user = :id", nativeQuery = true)
    UserBac findUserById(@Param("id") int id);
}
