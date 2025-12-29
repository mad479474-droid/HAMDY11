package repository;

import model.Task;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(String id);
    List<Task> findAll();
    boolean delete(String id);
    Task update(Task task);
    List<Task> findByStatus(String status);
}