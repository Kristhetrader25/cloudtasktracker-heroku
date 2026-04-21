package com.gcu.cloudtasktracker.model;

/**
 * Task represents a single task in the Azure version of the
 * Cloud Task Tracker application.
 * 
 * This version is a plain Java model class and is not connected
 * to a database.
 */
public class Task
{
    /**
     * Unique identifier for each task.
     */
    private Long id;

    /**
     * Title of the task.
     */
    private String title;

    /**
     * Description of the task.
     */
    private String description;

    /**
     * Due date of the task.
     */
    private String dueDate;

    /**
     * Current status of the task.
     */
    private String status;

    /**
     * Default constructor.
     */
    public Task()
    {
    }

    /**
     * Full constructor.
     * 
     * @param id unique task ID
     * @param title task title
     * @param description task description
     * @param dueDate due date of the task
     * @param status current task status
     */
    public Task(Long id, String title, String description, String dueDate, String status)
    {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
    }

    /**
     * Gets the task ID.
     * 
     * @return task ID
     */
    public Long getId()
    {
        return id;
    }

    /**
     * Sets the task ID.
     * 
     * @param id task ID
     */
    public void setId(Long id)
    {
        this.id = id;
    }

    /**
     * Gets the task title.
     * 
     * @return task title
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Sets the task title.
     * 
     * @param title task title
     */
    public void setTitle(String title)
    {
        this.title = title;
    }

    /**
     * Gets the task description.
     * 
     * @return task description
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * Sets the task description.
     * 
     * @param description task description
     */
    public void setDescription(String description)
    {
        this.description = description;
    }

    /**
     * Gets the due date.
     * 
     * @return due date
     */
    public String getDueDate()
    {
        return dueDate;
    }

    /**
     * Sets the due date.
     * 
     * @param dueDate due date
     */
    public void setDueDate(String dueDate)
    {
        this.dueDate = dueDate;
    }

    /**
     * Gets the task status.
     * 
     * @return task status
     */
    public String getStatus()
    {
        return status;
    }

    /**
     * Sets the task status.
     * 
     * @param status task status
     */
    public void setStatus(String status)
    {
        this.status = status;
    }
}