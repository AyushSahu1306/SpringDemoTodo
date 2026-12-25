package com.example.demo.controllers;

import com.example.demo.dtos.CreateTodoDTO;
import com.example.demo.dtos.UpdateTodoDTO;
import com.example.demo.schema.Todo;
import com.example.demo.services.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public Todo createTodo(@RequestBody CreateTodoDTO createTodoDTO){
        return  todoservice.createNewTodo(createTodoDTO);
    }

    @DeleteMapping("/{id}")
    public Todo deleteTodo(@PathVariable Integer id){
        return todoservice.deleteTodo(id);
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Integer id, @RequestBody UpdateTodoDTO updateTodoDTO){
        return todoservice.updateTodo(id, updateTodoDTO);
    }
    

}
