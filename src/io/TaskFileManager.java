package io;

import model.Task;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskFileManager {

    public static void saveToFile(List<Task> tasks, String filename) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        for (Task task : tasks) {
            writer.write(task.getName() + ";" + task.getPriority() + ";" + task.getDescription());
            writer.newLine();
        }
        writer.close();
    }

    public static List<Task> loadFromFile(String filename) throws IOException {
        List<Task> tasks = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(";", 3);
            String desc = parts.length > 2 ? parts[2] : "";
            tasks.add(new Task(parts[0], Integer.parseInt(parts[1]), desc));
        }
        reader.close();
        return tasks;
    }
}
