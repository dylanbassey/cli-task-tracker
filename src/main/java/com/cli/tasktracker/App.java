package com.cli.tasktracker;

import com.cli.tasktracker.actions.add;
import com.cli.tasktracker.actions.delete;
import com.cli.tasktracker.actions.list;
import com.cli.tasktracker.actions.markDone;
import com.cli.tasktracker.actions.markInProgress;
import com.cli.tasktracker.actions.update;

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "cli", description = "Welcome to CLI Task Manager!", mixinStandardHelpOptions = true, subcommands = {
        add.class, delete.class, update.class, list.class, markDone.class, markInProgress.class })

public class App implements Runnable {
    public static void main(String[] args) {
        int exitCode = new CommandLine(new App()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        System.out.println("Use a command. Try --help");
    }
}
