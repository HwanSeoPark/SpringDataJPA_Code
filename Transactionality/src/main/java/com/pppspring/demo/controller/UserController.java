package com.pppspring.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pppspring.demo.service.UserManagement;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserManagement userManagement;

    public UserController(UserManagement userManagement) {
        this.userManagement = userManagement;
    }

    @PostMapping("/role/add")
    public ResponseEntity<Void> addRoleToAllUsers(@RequestParam String roleName) {
        userManagement.addRoleToAllUsers(roleName);
        return ResponseEntity.ok().build();
    }

}