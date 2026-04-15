package com.cli.tasktracker.actions;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class init {

    public static void onInit() {
        File tasksJson = new File("tasks.json");

        try {
            if (tasksJson.createNewFile()) {
                try (FileWriter writer = new FileWriter(tasksJson)) {
                    writer.write("{\"tasks\": []}");
                }
                System.out.println("JSON store created");
            }
        } catch (IOException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}