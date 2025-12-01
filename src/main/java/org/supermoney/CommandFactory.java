package org.supermoney;

import org.supermoney.commands.*;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private final Map<String, Command> commands;

    public CommandFactory() {
        commands = new HashMap<>();
        commands.put("ADD_TASK", new AddTaskCommand());
        commands.put("COMPLETE_TASK", new CompleteTaskCommand());
        commands.put("SHOW_TASKS", new ShowTasksCommand());
        commands.put("SHOW_PRODUCTIVITY", new ShowProductivityCommand());
        commands.put("CATEGORY_SUMMARY", new CategorySummaryCommand());
    }

    public Command getCommand(String commandName) {
        return commands.get(commandName);
    }
}
