package com.example.demo.repositories;

import com.example.demo.schema.Todo;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository("InmemoryMapTodoRepository")
@Profile("prod")
public class InmemoryMapTodoRepository implements ITodorepository {

    private Map<String, Todo> todos = new HashMap<>();

    public List<Todo> findAll(){
        return new ArrayList<>(todos.values());
    }
}
