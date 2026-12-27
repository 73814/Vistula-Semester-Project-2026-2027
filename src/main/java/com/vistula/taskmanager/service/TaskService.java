package com.vistula.taskmanager.service;
import com.vistula.taskmanager.model.*;
import com.vistula.taskmanager.repository.TaskRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class TaskService {
 private final TaskRepository repository;
 public TaskService(TaskRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<Task> findAll(String status){
  if(status!=null&&!status.isBlank()&&!status.equalsIgnoreCase("ALL")) return repository.findByStatus(TaskStatus.valueOf(status.toUpperCase()));
  return repository.findAll(Sort.by(Sort.Direction.ASC,"dueDate").and(Sort.by("createdAt")));
 }
 public Task create(Task task){task.setId(null);if(task.getStatus()==null)task.setStatus(TaskStatus.TODO);if(task.getPriority()==null)task.setPriority(TaskPriority.MEDIUM);return repository.save(task);}
 public Task update(Long id,Task input){Task task=get(id);task.setTitle(input.getTitle());task.setDescription(input.getDescription());task.setCourse(input.getCourse());task.setDueDate(input.getDueDate());task.setPriority(input.getPriority());task.setStatus(input.getStatus());return repository.save(task);}
 public Task updateStatus(Long id,TaskStatus status){Task task=get(id);task.setStatus(status);return repository.save(task);}
 @Transactional(readOnly=true) public Task get(Long id){return repository.findById(id).orElseThrow(()->new TaskNotFoundException(id));}
 public void delete(Long id){if(!repository.existsById(id))throw new TaskNotFoundException(id);repository.deleteById(id);}
}