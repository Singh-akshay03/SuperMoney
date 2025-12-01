package org.supermoney.commands;

import org.supermoney.TaskTracker;

public class ShowTasksCommand implements Command {
    @Override
    public void execute(String[] args, TaskTracker taskTracker) {
        if (args.length >= 3) {
            String userName = args[1];
            String filter = args[2];
            taskTracker.showTasks(userName, filter);
        }
    }
}
