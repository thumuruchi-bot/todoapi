package todoapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TaskControllerTest {

    @Autowired
    private TaskRepository repository;

    @Test
    void testCreateTask() {
        Task task = new Task();
        task.setTitle("Study Java");
        task.setDescription("Practice Spring Boot");
        task.setStatus("DONE");
        task.setDueDate(LocalDate.of(2026, 12, 30));

        Task savedTask = repository.save(task);

        assertNotNull(savedTask.getId());
    }

    @Test
    void testFindTask() {
        Task task = new Task();
        task.setTitle("Learn Java");
        task.setStatus("DONE");

        Task savedTask = repository.save(task);

        assertTrue(repository.findById(savedTask.getId()).isPresent());
    }

    @Test
    void testDeleteTask() {
        Task task = new Task();
        task.setTitle("Delete Test");
        task.setStatus("DONE");

        Task savedTask = repository.save(task);

        repository.deleteById(savedTask.getId());

        assertFalse(repository.findById(savedTask.getId()).isPresent());
    }
}
