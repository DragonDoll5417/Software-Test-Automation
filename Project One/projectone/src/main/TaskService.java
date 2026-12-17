package main;

import java.util.HashMap;

public class TaskService {
    private HashMap<String, Task> idToTask = new HashMap();

    public TaskService() {
    }

    public void addTask(String taskId, String name, String description) {
        if (taskId != null && taskId.length() <= 10 && name != null && name.length() <= 20 && description != null && description.length() <= 50) {
            if (this.idToTask.containsKey(taskId)) {
                throw new IllegalArgumentException("Duplicate ID");
            } else {
                Task newTask = new Task(taskId, name, description);
                this.idToTask.put(taskId, newTask);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void deleteTask(String taskId) {
        if (!this.idToTask.containsKey(taskId)) {
            throw new IllegalArgumentException("ID Does not exist");
        } else {
            this.idToTask.remove(taskId);
        }
    }

    public Task getTask(String taskId) {
        if (!this.idToTask.containsKey(taskId)) {
            throw new IllegalArgumentException("ID Does not exist");
        } else {
            return (Task)this.idToTask.get(taskId);
        }
    }

    public void updateName(String taskId, String name) {
        if (!this.idToTask.containsKey(taskId)) {
            throw new IllegalArgumentException("ID Does not exist");
        } else {
            Task taskToUpdate = (Task)this.idToTask.get(taskId);
            taskToUpdate.setName(name);
        }
    }

    public void updateDescription(String taskId, String description) {
        if (!this.idToTask.containsKey(taskId)) {
            throw new IllegalArgumentException("ID Does not exist");
        } else {
            Task taskToUpdate = (Task)this.idToTask.get(taskId);
            taskToUpdate.setDescription(description);
        }
    }
}
