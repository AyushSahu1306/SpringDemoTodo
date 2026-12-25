package com.example.demo.repositories;

import com.example.demo.schema.Todo;

import java.util.List;
import java.util.Optional;

public interface ITodorepository {
    List<Todo> findAll();
    Todo save(Integer newTodoId,String todoContent);
    Optional<Todo> deleteById(Integer id);
    Optional<Todo> update(Integer id,String content);

}
