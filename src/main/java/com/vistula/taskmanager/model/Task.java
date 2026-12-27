package com.vistula.taskmanager.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="tasks")
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String title;
 @Size(max=1000) @Column(length=1000) private String description;
 @NotBlank @Size(max=60) @Column(nullable=false,length=60) private String course;
 private LocalDate dueDate;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TaskPriority priority=TaskPriority.MEDIUM;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TaskStatus status=TaskStatus.TODO;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 private LocalDateTime updatedAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();updatedAt=createdAt;}
 @PreUpdate void onUpdate(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
 public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
 public String getCourse(){return course;} public void setCourse(String course){this.course=course;}
 public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
 public TaskPriority getPriority(){return priority;} public void setPriority(TaskPriority priority){this.priority=priority;}
 public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus status){this.status=status;}
 public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}