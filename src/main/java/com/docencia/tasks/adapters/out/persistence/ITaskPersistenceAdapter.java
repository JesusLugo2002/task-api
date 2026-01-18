package com.docencia.tasks.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

public interface ITaskPersistenceAdapter {
  /**
   * Create a new task or update an existing one.
   * 
   * @param task - Task to create / update.
   * @return Task created / updated.
   */
  Task save(Task task);

  /**
   * Get all tasks.
   * 
   * @return List of tasks.
   */
  List<Task> findAll();

  /**
   * Get a task by id.
   * 
   * @param id - Task identifier.
   * @return An Optional<Task>
   */
  Optional<Task> findById(Long id);

  /**
   * Delete a task by id.
   * 
   * @param id - Task identifier.
   */
  void deleteById(Long id);

  /**
   * Check if a task exists by id.
   * 
   * @param id - Task identifier.
   * @return True if exists, false otherwise.
   */
  boolean existsById(Long id);
}
