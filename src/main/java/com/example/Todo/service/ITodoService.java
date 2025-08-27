package com.example.Todo.service;

import com.example.Todo.entity.TodoEntity;

import java.util.List;

public interface ITodoService {

    public List<TodoEntity> getAllTodo();

    public TodoEntity getTodoById(int id);
}
