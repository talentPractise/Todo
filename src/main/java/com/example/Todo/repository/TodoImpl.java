package com.example.Todo.repository;

import com.example.Todo.entity.TodoEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TodoImpl implements TodoRepository{
    private List<TodoEntity> todos;

    public TodoImpl() {
        todos = new ArrayList<>();
        todos.add(new TodoEntity(1L, "Bring Tea", "By 1pm"));
        todos.add(new TodoEntity(2L, "Bring Tea", "By 2pm"));
        todos.add(new TodoEntity(3L, "Bring Tea", "By 3pm"));
        todos.add(new TodoEntity(4L, "Bring Tea", "By 4pm"));
    }

    @Override
    public List<TodoEntity> findAll() {
        return todos;
    }

    @Override
    public Optional<TodoEntity> findById(int id) {
        for (TodoEntity entity : todos) {
            if (entity.getId() == id) {
                return Optional.of(entity);
            }
        }
        return Optional.empty();
    }
}
