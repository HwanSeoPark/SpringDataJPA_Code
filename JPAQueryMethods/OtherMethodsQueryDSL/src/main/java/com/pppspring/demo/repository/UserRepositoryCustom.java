package com.pppspring.demo.repository;

import java.util.List;

import com.pppspring.demo.entity.User;

public interface UserRepositoryCustom {
    List<User> customQueryMethod();
}