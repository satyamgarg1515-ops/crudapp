package com.example.crudapp.controller;

import com.example.crudapp.model.Task;
import com.example.crudapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // POST: /api/create
    @PostMapping("/create")
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // GET: /api/getALL
    @GetMapping("/getALL")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // GET: /api/gettask/{id}
    @GetMapping("/gettask/{id}")
    public Task getTask(@PathVariable Integer id) {
        return taskService.getTaskById(id);
    }

    // PUT: /api/updatetask/{id}
    @PutMapping("/updatetask/{id}")
    public Task updateTask(@PathVariable Integer id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // DELETE: /api/deletetask/{id}
    @DeleteMapping("/deletetask/{id}")
    public String deleteTask(@PathVariable Integer id) {
        return taskService.deleteTask(id);
    }
}