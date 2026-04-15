package com.cli.tasktracker.actions;

import com.cli.tasktracker.JsonHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "delete", description = "Delete a task")
public class delete implements Runnable {

    JsonHandler handler = new JsonHandler();

    @Parameters(index = "0", description = "Task being deleted")
    private int id;

    @Override
    public void run() {
        init.onInit();
        onDeleteHandler();
        System.out.println("Deleting task: " + id);
    }

    public void onDeleteHandler() {
        JsonNode root = handler.getJsonStore();
        ArrayNode tasks = (ArrayNode) root.get("tasks");

        if (tasks == null) {
            System.out.println("No tasks found");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            JsonNode task = tasks.get(i);

            if (task.get("id").asInt() == id) {
                tasks.remove(i);
                System.out.println("Deleted task with id: " + id);

                handler.overwriteStore(root); // overwrite file
                return;
            }
        }

        System.out.println("Task not found: " + id);

    }
}
