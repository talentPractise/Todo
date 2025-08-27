package com.example.Todo.controllers;


import com.example.Todo.entity.TodoEntity;
import com.example.Todo.service.ITodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
//@RequestMapping("")
public class TodoController {

    private ITodoService todoService;

    public TodoController(ITodoService todoService) {
        this.todoService = todoService;
    }


    @GetMapping("/get-todos")
    public ResponseEntity<List<TodoEntity>> getAllTodos(){
        return ResponseEntity.ok(todoService.getAllTodo());
    }
}
