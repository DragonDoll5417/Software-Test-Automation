package main;

import java.util.Comparator;

public class Task {
    private String id;
    private String name;
    private String description;
    public static Comparator<Task> compareById = new Comparator<Task>() {
        public int compare(Task t1, Task t2) {
            return t1.getId().compareTo(t2.getId());
        }
    };

    public Task(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return "Task ID: " + this.getId() + "\nName: " + this.getName() + "\nDescription: " + this.getDescription() + "\n";
    }
}