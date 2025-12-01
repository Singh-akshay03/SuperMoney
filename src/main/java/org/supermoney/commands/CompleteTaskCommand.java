package org.supermoney.commands;

import org.supermoney.TaskTracker;

public class CompleteTaskCommand implements Command {
    @Override
    public void execute(String[] args, TaskTracker taskTracker) {
        if (args.length >= 3) {
            String userName = args[1];
            String taskName = args[2];
            taskTracker.completeTask(userName, taskName);
        }
    }
}
