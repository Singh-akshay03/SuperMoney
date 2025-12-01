package org.supermoney;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String name;
    private final List<Task> tasks;

    public User(String name) {
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Task getTaskByName(String taskName) {
        for (Task task : tasks) {
            if (task.getName().equals(taskName)) {
                return task;
            }
        }
        return null;
    }

    public int getTotalTasks() {
        return tasks.size();
    }

    public int getCompletedTasks() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getCompletionPercentage() {
        if (tasks.isEmpty()) {
            return 0;
        }
        return (getCompletedTasks() * 100) / getTotalTasks();
    }
}
