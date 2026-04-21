package com.gcu.cloudtasktracker.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.springframework.stereotype.Service;
import com.gcu.cloudtasktracker.model.Task;

/**
 * TaskService provides simple in-memory task storage for the Azure version
 * of the Cloud Task Tracker application.
 * 
 * This service does not use a database. Instead, tasks are stored temporarily
 * in a list while the application is running.
 */
@Service
public class TaskService
{
    /**
     * Stores all tasks currently created during runtime.
     */
    private List<Task> tasks = new ArrayList<Task>();

    /**
     * Tracks the next task ID to assign.
     */
    private Long nextId = 1L;

    /**
     * Default constructor.
     * 
     * Adds a few starter tasks so the task list is not empty when the
     * application first runs.
     */
    public TaskService()
    {
        tasks.add(new Task(nextId++, "Azure Deployment Test",
                "Verify the application runs without a database",
                "2026-04-15", "In Progress"));

        tasks.add(new Task(nextId++, "Review Task Pages",
                "Confirm task list, add, edit, and delete pages work",
                "2026-04-16", "Not Started"));
    }

    /**
     * Returns all tasks currently stored in memory.
     * 
     * @return list of tasks
     */
    public List<Task> getAllTasks()
    {
        return tasks;
    }

    /**
     * Adds a new task to the in-memory task list.
     * 
     * A new ID is automatically assigned before the task is stored.
     * 
     * @param task the new task to add
     */
    public void addTask(Task task)
    {
        task.setId(nextId++);
        tasks.add(task);
    }

    /**
     * Deletes a task from the in-memory list by its ID.
     * 
     * This method loops through the task list and removes the first task
     * whose ID matches the provided ID value.
     * 
     * @param id the ID of the task to delete
     */
    public void deleteTask(Long id)
    {
        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext())
        {
            Task task = iterator.next();

            if (task.getId().equals(id))
            {
                iterator.remove();
                break;
            }
        }
    }

    /**
     * Finds a task in memory by its ID.
     * 
     * @param id the ID of the task to find
     * @return the matching task, or null if not found
     */
    public Task getTaskById(Long id)
    {
        for (Task task : tasks)
        {
            if (task.getId().equals(id))
            {
                return task;
            }
        }

        return null;
    }

    /**
     * Updates an existing task in memory.
     * 
     * This method finds the original task by ID and replaces its field values
     * with the updated values from the submitted task object.
     * 
     * @param updatedTask the task containing updated values
     */
    public void updateTask(Task updatedTask)
    {
        for (Task task : tasks)
        {
            if (task.getId().equals(updatedTask.getId()))
            {
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setDueDate(updatedTask.getDueDate());
                task.setStatus(updatedTask.getStatus());
                break;
            }
        }
    }
}