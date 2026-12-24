package com.example.demo.repositories;

import com.example.demo.schema.Todo;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@Profile("prod")
public class InmemoryMapTodoRepository implements ITodorepository {

    private Map<String, Todo> todos = new HashMap<>();

    public List<Todo> findAll(){
        return new ArrayList<>(todos.values());
    }

    public Todo save(Integer newTodoId,String todoContent){
        Todo todo = new Todo(newTodoId,todoContent);
        todos.put(todo.getId().toString(),todo);
        return todo;
    }
}
