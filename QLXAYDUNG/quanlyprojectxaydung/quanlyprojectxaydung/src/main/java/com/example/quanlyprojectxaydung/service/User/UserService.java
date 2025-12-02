package com.example.quanlyprojectxaydung.service.User;


import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;
import tools.jackson.databind.node.ObjectNode;

import java.util.List;
import java.util.Map;

public interface UserService {
    ResponseEntity<?> register(JsonNode userJson, String region);
    ResponseEntity<?> save(Map<String, Object> userJson, String option, String region);
    ResponseEntity<?> delete(long id, String region);
    Object getUserById(int id, String region);
    Object checkLogin(String username, String password, String region);

    // thêm phương thức lấy tất cả user
    List<?> getAllUsers(String region);
}
