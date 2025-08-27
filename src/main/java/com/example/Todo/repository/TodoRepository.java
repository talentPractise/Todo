package com.example.Todo.repository;

import com.example.Todo.entity.TodoEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepository {
    public List<TodoEntity> findAll();
    public Optional<TodoEntity> findById(int id);
}
