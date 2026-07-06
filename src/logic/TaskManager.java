package logic;

import model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) throws IllegalArgumentException {
        if (task.getName() == null || task.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa zadania nie może być pusta");
        }
        if (task.getPriority() < 1 || task.getPriority() > 10) {
            throw new IllegalArgumentException("Priorytet musi być w zakresie 1-10");
        }
        tasks.add(task);
    }

    public void updateTask(int index, Task updated) throws IllegalArgumentException {
        if (updated.getName() == null || updated.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa zadania nie może być pusta");
        }
        if (updated.getPriority() < 1 || updated.getPriority() > 10) {
            throw new IllegalArgumentException("Priorytet musi być w zakresie 1-10");
        }
        tasks.set(index, updated);
    }

    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }
}
