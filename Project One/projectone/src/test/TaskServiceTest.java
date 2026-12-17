package test;

import main.Task;
import main.TaskService;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {
    public static List<Task> tasks = new ArrayList();
    public static TaskService taskService;

    public TaskServiceTest() {
    }

    @BeforeEach
    public void resetTaskService() {
        taskService = new TaskService();
    }

    @Test
    public void invalidNameTest() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> taskService.addTask("1", "Go to the store kjk;lajdsf;lkjsj", "at 5pm"));
    }

    @Test
    public void invalidIdTest() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> taskService.addTask("234389874323", "name", "description"));
    }

    @Test
    public void invalidDescriptionTest() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> taskService.addTask("234389", "name", "welrekjosjdifjadjflakjdslgjaijweoiajlsdkjfaljglkasaf"));
    }

    @Test
    public void addValidTask() {
        taskService.addTask("1", "test", "description");
        Task testTask = taskService.getTask("1");
        Assertions.assertEquals("description", testTask.getDescription());
    }

    @Test
    public void deleteTaskMissingId() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> taskService.deleteTask("10"));
    }

    @Test
    public void deleteTask() {
        taskService.addTask("1", "test", "description");
        taskService.deleteTask("1");
    }

    @Test
    public void updateNameTest() {
        String newName = "newName";
        taskService.addTask("1", "name", "description");
        taskService.updateName("1", newName);
        Assertions.assertEquals(taskService.getTask("1").getName(), newName);
    }

    @Test
    public void updateDescriptionTest() {
        String newDescription = "newDescription";
        taskService.addTask("1", "name", "description");
        taskService.updateDescription("1", newDescription);
        Assertions.assertEquals(taskService.getTask("1").getDescription(), newDescription);
    }
}