package com.example.demo.repositories;

import com.example.demo.schema.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InmemoryMapTodoRepository implements ITodorepository {

    private Map<String, Todo> todos = new HashMap<>();

    public List<Todo> findAll(){
        return new ArrayList<>(todos.values());
    }
}
