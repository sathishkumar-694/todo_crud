package com.example.demo;

import com.example.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


import com.example.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository toDoRepo;

    public Todo createTodo(Todo todo) {
        return toDoRepo.save(todo);
    }

    public Todo updateTodo(Integer id, Todo todo) {
        Todo temp = toDoRepo.getById(id);
        temp.setDescription(todo.getDescription());
        temp.setCompleted(todo.isCompleted());
        return toDoRepo.save(temp);
    }


    public Todo getById(Integer id) {
        return toDoRepo.findById(id).orElse(null);
    }

    public List<Todo> getAllData() {
        return toDoRepo.findAll();
    }

    public List<Todo> deleteTodo(Integer id)
    {
        toDoRepo.deleteById(id);
        return toDoRepo.findAll();
    }

    public Page <Todo> getByPages(Integer p , Integer size)
    {
        Pageable pg = PageRequest.of(p,size);
        return toDoRepo.findAll(pg);
    }
}
