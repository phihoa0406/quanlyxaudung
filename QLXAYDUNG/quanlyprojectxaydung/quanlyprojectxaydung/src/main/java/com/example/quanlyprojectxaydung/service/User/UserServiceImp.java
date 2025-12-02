package com.example.quanlyprojectxaydung.service.User;


import com.example.quanlyprojectxaydung.bac.entity.RoleBac;
import com.example.quanlyprojectxaydung.bac.entity.UserBac;
import com.example.quanlyprojectxaydung.bac.repository.RoleBacRepository;
import com.example.quanlyprojectxaydung.bac.repository.UserBacRepository;
import com.example.quanlyprojectxaydung.nam.entity.RoleNam;
import com.example.quanlyprojectxaydung.nam.entity.UserNam;
import com.example.quanlyprojectxaydung.nam.repository.RoleNamRepository;
import com.example.quanlyprojectxaydung.nam.repository.UserNamRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImp implements UserService {

    private final ObjectMapper objectMapper;

    // Repositories Bắc
    @Autowired
    private UserBacRepository userBacRepo;
    @Autowired
    private RoleBacRepository roleBacRepo;

    // Repositories Nam
    @Autowired
    private UserNamRepository userNamRepo;
    @Autowired
    private RoleNamRepository roleNamRepo;

    public UserServiceImp(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    // ---------------------- LOGIN ----------------------
    @Override
//    public Object checkLogin(String username, String password, String region) {
//        if ("BAC".equalsIgnoreCase(region)) {
//            com.example.quanlyprojectxaydung.bac.entity.UserBac user = userBacRepo.findByUsername(username);
//            if (user != null && user.getPassword().equals(password)) return user;
//        } else {
//            com.example.quanlyprojectxaydung.nam.entity.UserNam user = userNamRepo.findByUsername(username);
//            if (user != null && user.getPassword().equals(password)) return user;
//        }
//        return null;
//    }
    public Map<String, Object> checkLogin(String username, String password, String region) {

        Map<String, Object> result = new HashMap<>();

        if ("BAC".equalsIgnoreCase(region)) {
            UserBac user = userBacRepo.findByUsername(username);

            if (user != null && user.getPassword().equals(password)) {

                // Chuyển listRoles thành list tên quyền
                List<String> roles = user.getListRoles()
                        .stream()
                        .map(RoleBac::getNameRole)
                        .toList();

                result.put("idUser", user.getIdUser());
                result.put("username", user.getUsername());
                result.put("firstName", user.getFirstName());
                result.put("lastName", user.getLastName());
                result.put("roles", roles);
                result.put("region", "BAC");

                return result;
            }

        } else {
            UserNam user = userNamRepo.findByUsername(username);

            if (user != null && user.getPassword().equals(password)) {

                List<String> roles = user.getListRoles()
                        .stream()
                        .map(RoleNam::getNameRole)
                        .toList();

                result.put("idUser", user.getIdUser());
                result.put("username", user.getUsername());
                result.put("firstName", user.getFirstName());
                result.put("lastName", user.getLastName());
                result.put("roles", roles);
                result.put("region", "NAM");

                return result;
            }
        }

        return null;
    }


    // ---------------------- REGISTER ----------------------
    @Override
    public ResponseEntity<?> register(JsonNode userJson, String region) {
        try {
            if ("BAC".equalsIgnoreCase(region)) {
                com.example.quanlyprojectxaydung.bac.entity.UserBac user = objectMapper.treeToValue(userJson,
                        com.example.quanlyprojectxaydung.bac.entity.UserBac.class);
                if (userBacRepo.existsByUsername(user.getUsername()))
                    return ResponseEntity.badRequest().body("Username đã tồn tại.");
                // Role mặc định
                List<RoleBac> roles = new ArrayList<>();
                roles.add(roleBacRepo.findByNameRole("CUSTOMER"));
                user.setListRoles(roles);
                userBacRepo.save(user);
            } else {
                com.example.quanlyprojectxaydung.nam.entity.UserNam user = objectMapper.treeToValue(userJson,
                        com.example.quanlyprojectxaydung.nam.entity.UserNam.class);
                if (userNamRepo.existsByUsername(user.getUsername()))
                    return ResponseEntity.badRequest().body("Username đã tồn tại.");
                List<com.example.quanlyprojectxaydung.nam.entity.RoleNam> roles = new ArrayList<>();
                roles.add(roleNamRepo.findByNameRole("CUSTOMER"));
                user.setListRoles(roles);
                userNamRepo.save(user);
            }
            return ResponseEntity.ok("Đăng ký thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Lỗi khi đăng ký");
        }
    }

    // ---------------------- SAVE ----------------------
    @Override
    public ResponseEntity<?> save(Map<String, Object> userJson, String option, String region) {
        try {

            // Lấy role trước
            Integer idRole = (Integer) userJson.get("role");

            // Xóa role khỏi JSON để convertValue không bị lỗi
            userJson.remove("role");

            if ("BAC".equalsIgnoreCase(region)) {

                UserBac user = objectMapper.convertValue(userJson, UserBac.class);

                RoleBac role = roleBacRepo.findById(idRole).orElse(null);
                user.setListRoles(List.of(role));

                userBacRepo.save(user);

            } else {

                UserNam user = objectMapper.convertValue(userJson, UserNam.class);

                RoleNam role = roleNamRepo.findById(idRole).orElse(null);
                user.setListRoles(List.of(role));

                userNamRepo.save(user);
            }

            return ResponseEntity.ok("Thành công");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Lỗi khi lưu user");
        }
    }

    // ---------------------- DELETE ----------------------
    @Override
    public ResponseEntity<?> delete(long id, String region) {
        try {
            if ("BAC".equalsIgnoreCase(region)) {
                if (!userBacRepo.existsById((int) id)) return ResponseEntity.notFound().build();
                userBacRepo.deleteById((int) id);
            } else {
                if (!userNamRepo.existsById((int) id)) return ResponseEntity.notFound().build();
                userNamRepo.deleteById((int) id);
            }
            return ResponseEntity.ok("Thành công");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    // ---------------------- GET BY ID ----------------------
    @Override
    public Object getUserById(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) return userBacRepo.findById(id).orElse(null);
        return userNamRepo.findById(id).orElse(null);
    }
    @Override
    public List<?> getAllUsers(String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return userBacRepo.findAll();
        } else {
            return userNamRepo.findAll();
        }
    }
}
