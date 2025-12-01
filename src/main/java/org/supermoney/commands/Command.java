package org.supermoney.commands;

import org.supermoney.TaskTracker;

public interface Command {
    void execute(String[] args, TaskTracker taskTracker);
}
