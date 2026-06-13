package com.student.taskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.taskmanager.model.Task;
import com.student.taskmanager.model.User;

public interface TaskRepository extends JpaRepository<Task,Long>{

    List<Task> findByUser(User user);
}