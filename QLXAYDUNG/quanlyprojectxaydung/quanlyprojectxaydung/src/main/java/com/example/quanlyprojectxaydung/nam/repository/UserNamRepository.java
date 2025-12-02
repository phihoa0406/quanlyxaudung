package com.example.quanlyprojectxaydung.nam.repository;

import com.example.quanlyprojectxaydung.nam.entity.UserNam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserNamRepository extends JpaRepository<UserNam, Integer> {

    boolean existsByUsername(String username);

    UserNam findByUsername(String username);

    @Query(value = "SELECT * FROM user WHERE id_user = :id", nativeQuery = true)
    UserNam findUserById(@Param("id") int id);
}
