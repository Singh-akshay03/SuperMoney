package org.supermoney.commands;

import org.supermoney.Category;
import org.supermoney.TaskTracker;

public class AddTaskCommand implements Command {
    @Override
    public void execute(String[] args, TaskTracker taskTracker) {
        if (args.length >= 6) {
            String assigner = args[1];
            String assignee = args[2];
            String taskName = args[3];
            Category category = Category.valueOf(args[4]);
            int hours = Integer.parseInt(args[5]);
            taskTracker.addTask(assigner, assignee, taskName, category, hours);
        }
    }
}
