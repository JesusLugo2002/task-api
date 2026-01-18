package com.docencia.tasks.business;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

public interface ITaskService {
  /**
   * Create a new task.
   * 
   * @param task - Task to create.
   * @return Task created
   */
  Task create(Task task);

  /**
   * Get all tasks.
   * 
   * @return List of tasks.
   */
  List<Task> getAll();

  /**
   * Get a task by id.
   * 
   * @param id - Task identifier
   * @return An Optional<Task>.
   */
  Optional<Task> getById(Long id);

  /**
   * Update an existing task.
   * 
   * @param id    - Task identifier.
   * @param patch - Task data to update.
   * @return Task updated.
   */
  Optional<Task> update(Long id, Task patch);

  /**
   * Delete an existing task by id.
   * 
   * @param id - Task identifier.
   * @return True if was deleted, false otherwise.
   */
  boolean delete(Long id);
}
