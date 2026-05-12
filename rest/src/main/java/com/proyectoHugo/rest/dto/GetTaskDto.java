package com.proyectoHugo.rest.dto;

import java.time.LocalDateTime;

import com.proyectoHugo.rest.model.Task;
import com.proyectoHugo.rest.users.NewUserResponse;

public record GetTaskDto(
        Long id,
        String title,
        String description,
        LocalDateTime createdAt,
        LocalDateTime deadline,
        NewUserResponse author){

    public static GetTaskDto of(Task t) {
        return new GetTaskDto(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getCreatedAt(),
                t.getDeadline(),
                NewUserResponse.of(t.getAuthor())
        );
    }
}