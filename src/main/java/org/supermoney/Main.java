package org.supermoney;

import org.supermoney.commands.Command;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskTracker taskTracker = new TaskTracker();
        CommandFactory commandFactory = new CommandFactory();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(" ");
            String commandName = parts[0];

            Command command = commandFactory.getCommand(commandName);
            if (command != null) {
                command.execute(parts, taskTracker);
            }
        }
        scanner.close();
    }
}