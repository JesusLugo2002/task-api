package com.docencia.tasks.adapters.in.api;

/**
 * Class TaskRequest.
 * Represents a task request with title, description and completed status.
 * 
 * @author JesusLugo2002.
 */
public class TaskRequest {
  private String title;
  private String description;
  private Boolean completed;

  /**
   * Empty constructor.
   */
  public TaskRequest() {
  }

  /**
   * Constructor with all fields.
   * 
   * @param title       - Task title.
   * @param description - Task description.
   * @param completed   - Task completed status.
   */
  public TaskRequest(String title, String description, Boolean completed) {
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public Boolean getCompleted() {
    return completed;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setCompleted(Boolean completed) {
    this.completed = completed;
  }
}
