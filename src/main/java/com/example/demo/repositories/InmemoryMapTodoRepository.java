package com.example.demo.repositories;

import com.example.demo.schema.Todo;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Todo> deleteById(Integer id){
        Optional<Todo> todo = Optional.ofNullable(todos.get(id.toString()));
        todo.ifPresent(t -> todos.remove(t.getId().toString()));
        return todo;
    }

    public Optional<Todo> update(Integer id, String content){
        Todo todo = todos.get(id.toString());
        if(todo == null){
            return Optional.empty();
        }
        todo.setContent(content);
        return Optional.of(todo);
    }
}
