package com.example.taskmanagement.model;

public class Task {
    private int id;
    private String title;
    private String priority;
    private int assignedTo;

    // Constructor không tham số
    public Task() {
    }

    // Constructor có tham số
    public Task(int id, String title, String priority, int assignedTo) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.assignedTo = assignedTo;
    }

    // Getter và Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public int getAssignedTo() { return assignedTo; }
    public void setAssignedTo(int assignedTo) { this.assignedTo = assignedTo; }
}