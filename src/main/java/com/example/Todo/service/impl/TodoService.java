package com.example.Todo.service.impl;

import com.example.Todo.entity.TodoEntity;
import com.example.Todo.repository.TodoRepository;
import com.example.Todo.service.ITodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService implements ITodoService {
    @Autowired
    TodoRepository todoRepository;

    @Override
    public List<TodoEntity> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    public TodoEntity getTodoById(int id) {
        TodoEntity todoEntity = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Cannot find todo")
        );
        return todoEntity;
    }
}
