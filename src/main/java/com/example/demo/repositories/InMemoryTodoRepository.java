package com.example.demo.repositories;

import com.example.demo.schema.Todo;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository("InMemoryTododRepository")
@Profile("dev")
public class InMemoryTodoRepository implements ITodorepository {
    private List<Todo> todos = new ArrayList<>(Arrays.asList(
            new Todo(1,"Buy groceries"),
            new Todo(2,"Gym"),
            new Todo(3,"Dinner")
    ));

    public List<Todo> findAll(){
        return todos;
    }

    public Todo save(Integer newTodoId,String todoContent){
        Todo todo = new Todo(newTodoId,todoContent);
        todos.add(todo);
        return todo;
    }

    public Optional<Todo> deleteById(Integer id){
        Optional<Todo> todo = todos.stream().filter(item -> item.getId().equals(id)).findFirst();
        todo.ifPresent(todos::remove);
        return todo;
    }

    public Optional<Todo> update(Integer id,String content){
        Optional<Todo> todoToBeUpdated =  todos.stream().filter(todo -> todo.getId().equals(id)).findFirst();
       todoToBeUpdated.ifPresent(todo -> todo.setContent(content));
       return todoToBeUpdated;
    }
}
