package com.example.demo.services;

import com.example.demo.dtos.CreateTodoDTO;
import com.example.demo.dtos.UpdateTodoDTO;
import com.example.demo.repositories.ITodorepository;
import com.example.demo.repositories.InMemoryTodoRepository;
import com.example.demo.schema.Todo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service

public class TodoService {

    private ITodorepository todoRepository;

    public TodoService(ITodorepository todorepository){
        this.todoRepository = todorepository;
    }


    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    public Todo createNewTodo(CreateTodoDTO createTodoDTO){
        Integer newTodoId = 1;
        List<Todo> todos = todoRepository.findAll();

        if(!todos.isEmpty()){
            Todo lastTodo = todos.get(todos.size()-1);
            newTodoId = lastTodo.getId()+1;
        }

        Todo newTodo = todoRepository.save(newTodoId,createTodoDTO.getContent());
        return newTodo;
    }

    public Todo deleteTodo(Integer id){
        Todo todo = todoRepository.deleteById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found"));
        return todo;
    }

    public Todo updateTodo(Integer id,UpdateTodoDTO updateTodoDTO){
        Todo todo = todoRepository.update(id, updateTodoDTO.getContent()).orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Todo not found"
        ));
        return todo;

    }
}
