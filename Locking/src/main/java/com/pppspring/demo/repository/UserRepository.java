package com.pppspring.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pppspring.demo.entity.User;

import jakarta.persistence.LockModeType;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
	// Pessimistic Lock을 사용한 조회
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<User> findById(Long id);
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from User u")
    List<User> findAllUsers();
    
    //@Lock(LockModeType.PESSIMISTIC_WRITE)
    
}