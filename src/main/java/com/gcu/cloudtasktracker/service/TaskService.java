package com.gcu.cloudtasktracker.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gcu.cloudtasktracker.model.Task;
import com.gcu.cloudtasktracker.repository.TaskRepository;

/**
 * TaskService provides database-backed task management for the application.
 * 
 * This service communicates with the TaskRepository to perform CRUD
 * operations against the MySQL database.
 */
@Service
public class TaskService
{
    /**
     * Repository object used to access task records in the database.
     */
    @Autowired
    private TaskRepository taskRepository;

    /**
     * Returns all tasks stored in the database.
     * 
     * @return list of tasks
     */
    public List<Task> getAllTasks()
    {
        return taskRepository.findAll();
    }

    /**
     * Adds a new task to the database.
     * 
     * @param task the new task to add
     */
    public void addTask(Task task)
    {
        taskRepository.save(task);
    }

    /**
     * Deletes a task from the database by its ID.
     * 
     * @param id the ID of the task to delete
     */
    public void deleteTask(Long id)
    {
        taskRepository.deleteById(id);
    }

    /**
     * Finds a task in the database by its ID.
     * 
     * @param id the ID of the task to find
     * @return the matching task, or null if not found
     */
    public Task getTaskById(Long id)
    {
        Optional<Task> taskOptional = taskRepository.findById(id);

        if (taskOptional.isPresent())
        {
            return taskOptional.get();
        }

        return null;
    }

    /**
     * Updates an existing task in the database.
     * 
     * Since the submitted task already contains an ID, the save() method
     * updates the existing record instead of creating a new one.
     * 
     * @param updatedTask the task containing updated values
     */
    public void updateTask(Task updatedTask)
    {
        taskRepository.save(updatedTask);
    }
}