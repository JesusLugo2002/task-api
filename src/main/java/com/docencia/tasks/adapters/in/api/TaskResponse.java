package com.docencia.tasks.adapters.in.api;

/**
 * Class TaskResponse.
 * Represents a task response with id, title, description and completed status.
 * 
 * @author JesusLugo2002.
 */
public class TaskResponse {
  private Long id;
  private String title;
  private String description;
  private boolean completed;

  /**
   * Empty constructor.
   */
  public TaskResponse() {
  }

  /**
   * Constructor with all fields.
   * 
   * @param id          - Unique identifier.
   * @param title       - Task title.
   * @param description - Task description.
   * @param completed   - Task completed status.
   */
  public TaskResponse(Long id, String title, String description, boolean completed) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  public Long getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public boolean isCompleted() {
    return completed;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setCompleted(boolean completed) {
    this.completed = completed;
  }
}
