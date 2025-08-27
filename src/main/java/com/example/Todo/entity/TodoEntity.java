package com.example.Todo.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
public class TodoEntity {

    private Long id;
    private String title;
    private String description;
}
