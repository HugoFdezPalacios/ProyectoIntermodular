package com.proyectoHugo.rest.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.proyectoHugo.rest.dto.EditTaskDto;
import com.proyectoHugo.rest.dto.GetTaskDto;
import com.proyectoHugo.rest.service.TaskService;
import com.proyectoHugo.rest.users.User;

import java.util.List;

@RestController
@RequestMapping("/task")
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/")
    public List<GetTaskDto> findAll() {
        return taskService.findAll().stream().map(GetTaskDto::of).toList();
    }

    @PostMapping("/")
    public ResponseEntity<GetTaskDto> save(@RequestBody EditTaskDto cmd, @AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(GetTaskDto.of(taskService.save(cmd, user)));
    }

    @PutMapping("/{id}")
    public GetTaskDto edit(@RequestBody EditTaskDto cmd, @PathVariable Long id) {
        return GetTaskDto.of(taskService.edit(cmd, id));
    }

    @PreAuthorize("@ownerCheck.check(#id, authentication.principal.getId())")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}