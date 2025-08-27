package com.example.Todo.service.impl;

import com.example.Todo.entity.TodoEntity;
import com.example.Todo.service.ITodoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService implements ITodoService {

    private List<TodoEntity> todos;

    public TodoService() {
        todos = new ArrayList<>();
        todos.add(new TodoEntity(1L, "Bring Tea", "By 1pm"));
        todos.add(new TodoEntity(2L, "Bring Tea", "By 2pm"));
        todos.add(new TodoEntity(3L, "Bring Tea", "By 3pm"));
        todos.add(new TodoEntity(4L, "Bring Tea", "By 4pm"));
    }

    @Override
    public List<TodoEntity> getAllTodo() {
        return todos;
    }
}
