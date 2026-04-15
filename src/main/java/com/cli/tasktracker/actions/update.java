package com.cli.tasktracker.actions;

import java.time.LocalDateTime;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "update", description = "Update description of task")
public class update implements Runnable {

    JsonHandler handler = new JsonHandler();
    LocalDateTime today = LocalDateTime.now();

    @Parameters(index = "0", description = "Id of task being updated")
    private int id;

    @Parameters(index = "1", description = "Value of updated description")
    private String value;

    @Override
    public void run() {
        init.onInit();
        onUpdateHandler();
        System.out.println("Updating " + id + "with: " + value);
    }

    public void onUpdateHandler() {
        JsonNode root = handler.getJsonStore();
        ArrayNode tasks = (ArrayNode) root.get("tasks");

        if (tasks.isNull() || tasks.size() == 0) {
            System.out.println("No tasks found");
        }

        for (int i = 0; i < tasks.size(); i++) {
            JsonNode task = tasks.get(i);

            if (task.get("id").asInt() == id) {

                ObjectNode mutableTask = (ObjectNode) task;
                mutableTask.put("description", value);
                mutableTask.put("updatedAt", today.toString());

                handler.overwriteStore(root);
                System.out.println("Task updated");

                return;
            }
        }
    }

}
