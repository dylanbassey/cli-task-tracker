package com.cli.tasktracker;

import java.io.File;
import java.io.FileWriter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

public class JsonHandler {

    ObjectMapper obj = new ObjectMapper();
    File jsonTasks = new File("tasks.json");

    public JsonNode getJsonStore() {

        try {
            if (jsonTasks.canRead() && jsonTasks.exists()) {
                JsonNode convertedJson = obj.readTree(jsonTasks);
                return convertedJson;
            } else {
                System.out.println("File can not be read");
                return obj.createObjectNode();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return obj.createObjectNode();
        }
    }

    public void addToJsonStore(JsonNode newTask) {
        try {
            JsonNode root = getJsonStore();
            ArrayNode tasks = (ArrayNode) root.get("tasks");

            tasks.add(newTask);

            try (FileWriter writer = new FileWriter(jsonTasks)) { // 🔥 overwrite
                writer.write(obj.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(root));
            }

        } catch (Exception e) {
            System.out.println("Error writing JSON: " + e.getMessage());
        }
    }

    public void overwriteStore(JsonNode root) {
        try (FileWriter writer = new FileWriter(jsonTasks, false)) {
            writer.write(obj.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(root));
        } catch (Exception e) {
            System.out.println("Error overwriting JSON: " + e.getMessage());
        }
    }

}
