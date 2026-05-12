package com.proyectoHugo.rest.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoHugo.rest.model.Task;
import com.proyectoHugo.rest.users.User;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByAuthor(User author);

}