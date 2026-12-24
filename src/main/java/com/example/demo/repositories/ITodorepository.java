package com.example.demo.repositories;

import com.example.demo.schema.Todo;

import java.util.List;

public interface ITodorepository {
    List<Todo> findAll();
    Todo save(Integer newTodoId,String todoContent);
//    void update(String id);
//    void delete(String id);
}
