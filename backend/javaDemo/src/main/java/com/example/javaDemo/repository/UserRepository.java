package com.example.javaDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.javaDemo.model.User;
public interface UserRepository extends JpaRepository<User,Long>{}
