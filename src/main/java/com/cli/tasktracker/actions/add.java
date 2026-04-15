package com.cli.tasktracker.actions;

import java.time.LocalDateTime;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "add", description = "Add a new task")
public class add implements Runnable {

    LocalDateTime today = LocalDateTime.now();
    JsonHandler handler = new JsonHandler();

    @Parameters(index = "0", description = "Added new task")
    private String task;

    @Override
    public void run() {
        init.onInit();
        onAddHandler();
        System.out.println("Task added: " + task);
    }

    public void onAddHandler() {
        ObjectMapper object = new ObjectMapper();
        ObjectNode jsonNode = object.createObjectNode();
        JsonNode currentFile = handler.getJsonStore();

        jsonNode.put("id", getNextId(currentFile));
        jsonNode.put("description", task);
        jsonNode.put("status", "todo");
        jsonNode.put("createdAt", today.toString());

        handler.addToJsonStore(jsonNode);
    }

    public int getNextId(JsonNode root) {
        JsonNode tasks = root.get("tasks");

        if (tasks == null || !tasks.isArray() || tasks.size() == 0) {
            return 1;
        }

        int maxId = 0;

        for (JsonNode task : tasks) {
            int id = task.get("id").asInt();
            if (id > maxId) {
                maxId = id;
            }
        }

        return maxId + 1;
    }
}
