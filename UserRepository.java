package com.zoho.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.zoho.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

}