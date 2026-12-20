package com.example.demo.services;

import com.example.demo.repositories.ITodorepository;
import com.example.demo.repositories.InMemoryTodoRepository;
import com.example.demo.schema.Todo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TodoService {

    private ITodorepository todoRepository;


    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }
}
