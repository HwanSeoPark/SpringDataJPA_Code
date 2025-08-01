package com.pppspring.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pppspring.demo.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}