package com.example.todobackend.service;

import com.example.todobackend.model.Todo;
import com.example.todobackend.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public Todo create(Todo todo) {
        return repo.save(todo);
    }

    public List<Todo> findAll() {
        return repo.findAll();
    }

    public Optional<Todo> findById(Long id) {
        return repo.findById(id);
    }

    public Todo update(Long id, Todo updated) {
        return repo.findById(id).map(todo -> {
            todo.setTitle(updated.getTitle());
            todo.setDescription(updated.getDescription());
            todo.setCompleted(updated.isCompleted());
            return repo.save(todo);
        }).orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
