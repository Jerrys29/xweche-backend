package com.xweche.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xweche.entity.User;
import com.xweche.entity.UserRole;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByPhone(String phone);
    
    Optional<User> findByPhoneAndRole(String phone, UserRole role);
    
    boolean existsByPhone(String phone);
}