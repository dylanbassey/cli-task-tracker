package com.cli.tasktracker.actions;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "list", description = "List tasks")
public class list implements Runnable {

    JsonHandler handler = new JsonHandler();

    @Option(names = "--status", description = "Filter by status")
    private String status;

    @Override
    public void run() {
        init.onInit();
        onListHandler();
    }

    public void onListHandler() {
        JsonNode root = handler.getJsonStore();
        ArrayNode tasks = (ArrayNode) root.get("tasks");

        if (tasks == null || tasks.size() == 0) {
            System.out.println("No tasks found");
            return;
        }

        for (JsonNode task : tasks) {
            if (status == null) {
                System.out.println(
                        "ID: " + task.get("id").asInt() +
                                " | " + task.get("description").asText() +
                                " | Status: " + task.get("status").asText());
            } else if (task.get("status").asText().equalsIgnoreCase(status)) {
                System.out.println(
                        "ID: " + task.get("id").asInt() +
                                " | " + task.get("description").asText() +
                                " | Status: " + task.get("status").asText());
            }
        }
    }
}
