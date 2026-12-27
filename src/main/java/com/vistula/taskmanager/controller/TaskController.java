package com.vistula.taskmanager.controller;
import com.vistula.taskmanager.model.*;
import com.vistula.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/tasks") @CrossOrigin
public class TaskController {
 private final TaskService service;
 public TaskController(TaskService service){this.service=service;}
 @GetMapping public List<Task> all(@RequestParam(required=false) String status){return service.findAll(status);}
 @GetMapping("/{id}") public Task one(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Task create(@Valid @RequestBody Task task){return service.create(task);}
 @PutMapping("/{id}") public Task update(@PathVariable Long id,@Valid @RequestBody Task task){return service.update(id,task);}
 @PatchMapping("/{id}/status") public Task status(@PathVariable Long id,@RequestBody Map<String,String> body){return service.updateStatus(id,TaskStatus.valueOf(body.get("status").toUpperCase()));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}