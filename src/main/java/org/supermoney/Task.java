package org.supermoney;

public class Task {
    private final String name;
    private final Category category;
    private final int hours;
    private TaskStatus status;

    public Task(String name, Category category, int hours) {
        this.name = name;
        this.category = category;
        this.hours = hours;
        this.status = TaskStatus.PENDING;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public int getHours() {
        return hours;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public boolean isCompleted() {
        return status == TaskStatus.COMPLETED;
    }

    public void markCompleted() {
        this.status = TaskStatus.COMPLETED;
    }

    public String getFormattedHours() {
        return hours == 1 ? hours + " hr" : hours + " hrs";
    }

    public String getStatusIcon() {
        return status == TaskStatus.COMPLETED ? "✓" : " ";
    }
}
