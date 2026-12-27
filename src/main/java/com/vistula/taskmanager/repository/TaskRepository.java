package com.vistula.taskmanager.repository;
import com.vistula.taskmanager.model.Task;
import com.vistula.taskmanager.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TaskRepository extends JpaRepository<Task,Long> { List<Task> findByStatus(TaskStatus status); }