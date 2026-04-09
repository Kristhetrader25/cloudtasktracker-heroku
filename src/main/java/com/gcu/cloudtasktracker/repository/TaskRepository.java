package com.gcu.cloudtasktracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gcu.cloudtasktracker.model.Task;

/**
 * TaskRepository provides database access methods for Task entities.
 * 
 * By extending JpaRepository, this interface automatically inherits
 * standard CRUD operations such as save, findAll, findById, and deleteById.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long>
{
}