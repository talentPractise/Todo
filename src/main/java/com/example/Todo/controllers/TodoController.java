package com.example.Todo.controllers;


import com.example.Todo.entity.TodoEntity;
import com.example.Todo.service.ITodoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
//@RequestMapping("")
public class TodoController {

    @Autowired
    private ITodoService todoService;

//    public TodoController(ITodoService todoService) {
//        this.todoService = todoService;
//    }


    @GetMapping("/get-todos")
    public ResponseEntity<List<TodoEntity>> getAllTodos(@RequestParam(required = false) Long id){
        System.out.println(id);
        return ResponseEntity.ok(todoService.getAllTodo());
    }

    @GetMapping("/get-todo/{id}")
    public ResponseEntity<TodoEntity> getTodoById(@PathVariable int id){
        TodoEntity todoEntity = todoService.getTodoById(id);
        return ResponseEntity.ok(todoEntity);
    }
}
