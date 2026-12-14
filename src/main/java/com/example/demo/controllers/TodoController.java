package com.example.demo.controllers;

import com.example.demo.schema.Todo;
import com.example.demo.services.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")
@AllArgsConstructor

public class TodoController {

    private TodoService todoservice;

    @GetMapping
    public List<Todo> getAllTodos(){
        return todoservice.getAllTodos();
    }
}
