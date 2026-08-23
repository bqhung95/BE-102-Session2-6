package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public TaskRepository() {
        // Khởi tạo dữ liệu mẫu
        tasks.add(new Task(1, "Task 1", "high", 1));
        tasks.add(new Task(2, "Task 2", "medium", 2));
        tasks.add(new Task(3, "Task 3", "low", 1));
        idCounter.set(4);
    }

    // Thêm task mới
    public Task save(Task task) {
        int newId = idCounter.getAndIncrement();
        task.setId(newId);
        tasks.add(task);
        return task;
    }

    // Tìm task theo id
    public Task findById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Cập nhật task
    public Task save(int id, Task task) {
        Task existingTask = findById(id);
        if (existingTask != null) {
            // Cập nhật thông tin task
            existingTask.setTitle(task.getTitle());
            existingTask.setPriority(task.getPriority());
            existingTask.setAssignedTo(task.getAssignedTo());
            return existingTask;
        }
        return null; // Không tìm thấy task
    }

    // Xóa task
    public Task deleteById(int id) {
        Task task = findById(id);
        if (task != null) {
            tasks.remove(task);
            return task;
        }
        return null; // Không tìm thấy task
    }

    // Lấy tất cả tasks
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }
}