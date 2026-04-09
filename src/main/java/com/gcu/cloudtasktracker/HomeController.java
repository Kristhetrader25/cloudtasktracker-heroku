package com.gcu.cloudtasktracker;

import com.gcu.cloudtasktracker.model.Task;
import com.gcu.cloudtasktracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * HomeController handles requests for the home page, task list page,
 * add task form, edit task form, and delete task action.
 */
@Controller
public class HomeController
{
    /**
     * Logger used to log application events.
     */
    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    /**
     * Service object used to manage task data in memory.
     */
    @Autowired
    private TaskService taskService;

    /**
     * Displays the home page.
     * 
     * @return the index page
     */
    @GetMapping("/")
    public String showHomePage()
    {
        logger.info("Accessed Home Page");
        return "index";
    }

    /**
     * Displays the task list page.
     * 
     * @param model the model used to pass data to the view
     * @return the tasks page
     */
    @GetMapping("/tasks")
    public String showTasksPage(Model model)
    {
        logger.info("Viewing all tasks");
        model.addAttribute("tasks", taskService.getAllTasks());
        return "tasks";
    }

    /**
     * Displays the add task form page.
     * 
     * @param model the model used to pass data to the view
     * @return the add-task page
     */
    @GetMapping("/addTask")
    public String showAddTaskPage(Model model)
    {
        logger.info("Accessed Add Task Page");
        model.addAttribute("task", new Task());
        return "add-task";
    }

    /**
     * Processes the submitted add task form.
     * 
     * @param task the task submitted from the form
     * @return redirect to the tasks page
     */
    @PostMapping("/addTask")
    public String submitTask(@ModelAttribute("task") Task task)
    {
        logger.info("Adding new task: {}", task.getTitle());
        taskService.addTask(task);
        return "redirect:/tasks";
    }

    /**
     * Displays the edit task form.
     * 
     * @param id task ID
     * @param model model object
     * @return edit-task page
     */
    @GetMapping("/editTask/{id}")
    public String showEditTaskPage(@PathVariable("id") Long id, Model model)
    {
        logger.info("Editing task with ID: {}", id);
        Task task = taskService.getTaskById(id);
        model.addAttribute("task", task);
        return "edit-task";
    }

    /**
     * Updates a task.
     * 
     * @param task updated task
     * @return redirect to tasks page
     */
    @PostMapping("/updateTask")
    public String updateTask(@ModelAttribute("task") Task task)
    {
        logger.info("Updating task with ID: {}", task.getId());
        taskService.updateTask(task);
        return "redirect:/tasks";
    }

    /**
     * Deletes a task.
     * 
     * @param id task ID
     * @return redirect to tasks page
     */
    @GetMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable("id") Long id)
    {
        logger.warn("Deleting task with ID: {}", id);
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}