package com.example.taskmanagement.service;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    // Tạo task mới
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // Lấy tất cả tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Lấy task theo id
    public Task getTaskById(int id) {
        return taskRepository.findById(id);
    }

    // Cập nhật task
    public Task updateTask(int id, Task task) {
        return taskRepository.save(id, task);
    }

    // Xóa task
    public Task deleteTask(int id) {
        return taskRepository.deleteById(id);
    }
}