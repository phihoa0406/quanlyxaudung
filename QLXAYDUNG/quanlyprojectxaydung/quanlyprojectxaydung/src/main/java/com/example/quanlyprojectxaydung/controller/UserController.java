package com.example.quanlyprojectxaydung.controller;
import java.util.Map;


import com.example.quanlyprojectxaydung.service.User.UserService;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.node.ObjectNode;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/all")
    public List<?> getAllUsers(@RequestParam String region) {
        var a = userService.getAllUsers((region));

        return a;

    }

    // Lấy user theo id
    @GetMapping("/{id}")
    public Object getUserById(@PathVariable int id,
                              @RequestParam String region) {
        return userService.getUserById(id, region);
    }

    // Thêm user (register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody JsonNode userJson) {
        String region = userJson.has("region") ? userJson.get("region").asText() : null;
        if (region == null || region.isEmpty()) {
            return ResponseEntity.badRequest().body("Thiếu region trong request body");
        }
        return userService.register(userJson, region);
    }

    // Thêm hoặc cập nhật user
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Map<String, Object> userJson,
                                  @RequestParam String option,
                                  @RequestParam String region) {
        return userService.save(userJson, option, region);
    }
//    @PostMapping("/save")
//    public ResponseEntity<?> save(@RequestBody Map<String, Object> userJson,
//                                  @RequestParam String option,
//                                  @RequestParam String region) {
//        return userService.save(userJson, option, region);
//    }


    // Xóa user
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id,
                                    @RequestParam String region) {
        return userService.delete(id, region);
    }

    // Check login
    @PostMapping("/login")
    public Object checkLogin(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String region) {
        return userService.checkLogin(username, password, region);
    }
}
