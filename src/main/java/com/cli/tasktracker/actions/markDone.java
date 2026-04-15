package com.cli.tasktracker.actions;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "mark-done", description = "mark task done")
public class markDone implements Runnable {

    JsonHandler handler = new JsonHandler();

    @Parameters(index = "0", description = "given id of task to be marked done")
    private int id;

    public void run() {
        init.onInit();
        onMarkDoneHandler();
        System.out.println("Marking task with id " + id + " done");
    }

    public void onMarkDoneHandler() {
        JsonNode root = handler.getJsonStore();
        ArrayNode tasks = (ArrayNode) root.get("tasks");

        for (int i = 0; i < tasks.size(); i++) {
            JsonNode task = tasks.get(i);

            if (task.get("id").asInt() == id) {
                ObjectNode mutableTask = (ObjectNode) task;
                mutableTask.put("status", "Done");

                handler.overwriteStore(root);
            }
        }

    }

}
