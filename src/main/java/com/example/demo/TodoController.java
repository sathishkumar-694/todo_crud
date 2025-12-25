package com.example.demo;

import com.example.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("/wel")
    public String mess()
    {
        return "WElcome";
    }
    @GetMapping("/get")
    public List<Todo> getAll()
    {
        return todoService.getAllData();
    }

    @GetMapping("/page")
    public Page<Todo> getByPage(@RequestParam Integer page , @RequestParam Integer size)
    {
        return todoService.getByPages(page,size);
    }
    @PostMapping("/create")
    public Todo create(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    @GetMapping("/get/{id}")
    public Todo findById(@PathVariable Integer id) {
        return todoService.getById(id);
    }
    @PutMapping("/update/{id}")
    public Todo updateTodo(@RequestBody Todo todo ,@PathVariable Integer id)
    {
        return todoService.updateTodo(id,todo);
    }

    @DeleteMapping("delete/{id}")
    public List<Todo> deleteTodo(@PathVariable Integer id)
    {
        return todoService.deleteTodo(id);
    }

}
