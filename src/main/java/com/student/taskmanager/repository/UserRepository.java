package com.student.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.taskmanager.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmailAndPassword(String email,String password);
}