package com.example.crudapp.service;

import com.example.crudapp.model.Task;
import com.example.crudapp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // CREATE
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // GET ALL
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // GET BY ID
    public Task getTaskById(Integer id) {
        Optional<Task> task = taskRepository.findById(id);
        return task.orElse(null);
    }

    // UPDATE
    public Task updateTask(Integer id, Task updatedTask) {
        Task existing = taskRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(updatedTask.getTitle());
            existing.setStatus(updatedTask.getStatus());
            return taskRepository.save(existing);
        }
        return null;
    }

    // DELETE
    public String deleteTask(Integer id) {
        taskRepository.deleteById(id);
        return "Task deleted successfully";
    }
}