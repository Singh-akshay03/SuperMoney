package org.supermoney;

import java.util.*;

public class TaskTracker {
    private  Map<String, User> users;

    public TaskTracker() {
        this.users = new HashMap<>();
    }

    private User getOrCreateUser(String userName) {
        User user = users.get(userName);
        if (user == null) {
            user = new User(userName);
            users.put(userName, user);
        }
        return user;
    }

    public void addTask(String assignerName, String assigneeName, String taskName, Category category, int hours) {
        getOrCreateUser(assignerName);
        User assignee = getOrCreateUser(assigneeName);
        Task task = new Task(taskName, category, hours);
        assignee.addTask(task);
    }

    public void completeTask(String userName, String taskName) {
        User user = users.get(userName);
        if (user != null) {
            Task task = user.getTaskByName(taskName);
            if (task != null) {
                task.markCompleted();
            }
        }
    }

    public void showTasks(String userName, String filter) {
        User user = users.get(userName);
        if (user == null) {
            throw new RuntimeException("User Does Not Exist");
        }
        System.out.println("Tasks for " + userName + ":");
        List<Task> tasks = user.getTasks();

        for (Task task : tasks) {
            if (filter.equals("ALL") ||
                (filter.equals("PENDING") && !task.isCompleted()) ||
                (filter.equals("COMPLETED") && task.isCompleted())) {
                System.out.println("[" + task.getStatusIcon() + "] " + task.getName() +
                                 " (" + task.getCategory() + " - " + task.getFormattedHours() + ")");
            }
        }
    }

    public void showProductivity() {
        System.out.println("Productivity Report:");
        System.out.println("name     | total | completed | %");
        System.out.println("---------|-------|-----------|-----");

        List<String> userNames = new ArrayList<>(users.keySet());
        Collections.sort(userNames);

        for (String userName : userNames) {
            User user = users.get(userName);
            int totalTasks = user.getTotalTasks();
            if (totalTasks > 0) {
                System.out.println(userName + " | " + totalTasks + " | " +
                                 user.getCompletedTasks() + " | " +
                                 user.getCompletionPercentage() + "%");
            }
        }
    }

    public void showCategorySummary() {
        System.out.println("Category Summary:");
        Map<Category, Integer> categoryHours = new HashMap<>();

        for (User user : users.values()) {
            for (Task task : user.getTasks()) {
                categoryHours.merge(task.getCategory(), task.getHours(), Integer::sum);
            }
        }

        List<Category> categories = new ArrayList<>(categoryHours.keySet());
        Collections.sort(categories);

        for (Category category : categories) {
            int hours = categoryHours.get(category);
            System.out.println(category + " → " + hours + " " + "hrs");
        }
    }
}
