package org.supermoney.commands;

import org.supermoney.TaskTracker;

public class ShowProductivityCommand implements Command {
    @Override
    public void execute(String[] args, TaskTracker taskTracker) {
        taskTracker.showProductivity();
    }
}
