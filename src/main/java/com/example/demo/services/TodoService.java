package com.example.demo.services;

import com.example.demo.repositories.ITodorepository;
import com.example.demo.repositories.InMemoryTodoRepository;
import com.example.demo.schema.Todo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TodoService {

    private ITodorepository todoRepository;

    public TodoService(ITodorepository todorepository){
        this.todoRepository = todorepository;
    }


    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }
}
