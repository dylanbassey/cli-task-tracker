package com.cli.tasktracker.actions;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "mark-in-progress", description = "Change status to in-progress")
public class markInProgress implements Runnable {

    JsonHandler handler = new JsonHandler();

    @Parameters(index = "0", description = "id of given task to mark in-progress")
    private int id;

    @Override
    public void run() {
        init.onInit();
        onMarkInProgressHandler();
        System.out.println("Changing status of id: " + id + " to in-progress");
    }

    public void onMarkInProgressHandler() {
        JsonNode root = handler.getJsonStore();
        ArrayNode tasks = (ArrayNode) root.get("tasks");

        for (int i = 0; i < tasks.size(); i++) {
            JsonNode task = tasks.get(i);

            if (task.get("id").asInt() == id) {
                ObjectNode mutableTask = (ObjectNode) task;
                mutableTask.put("status", "in-progress");

                handler.overwriteStore(root);
            }
        }
    }

}