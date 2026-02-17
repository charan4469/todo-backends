package com.example.todo.service;

import com.example.todo.entity.Todo;
import java.util.List;

public interface TodoService {
    Todo createTodo(Todo todo);
    List<Todo> getAllTodos();
    Todo updateTodo(Long id, Todo todo);
    void deleteTodo(Long id);
}
