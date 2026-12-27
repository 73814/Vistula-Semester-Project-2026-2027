package com.vistula.taskmanager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vistula.taskmanager.model.*;
import com.vistula.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class TaskManagerApplicationTests {
 @Autowired MockMvc mvc; @Autowired TaskRepository repository; @Autowired ObjectMapper mapper;
 @BeforeEach void clean(){repository.deleteAll();}
 @Test void createsAndListsTask() throws Exception {
  Task task=new Task();task.setTitle("Prepare database report");task.setCourse("Databases");task.setPriority(TaskPriority.HIGH);
  mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(task))).andExpect(status().isCreated()).andExpect(jsonPath("$.id",notNullValue())).andExpect(jsonPath("$.title",is("Prepare database report")));
  mvc.perform(get("/api/tasks")).andExpect(status().isOk()).andExpect(jsonPath("$",hasSize(1)));
 }
 @Test void rejectsTaskWithoutTitle() throws Exception {
  mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content("{\"course\":\"Databases\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.error",containsString("title")));
 }
 @Test void returnsNotFoundForMissingTask() throws Exception {
  mvc.perform(get("/api/tasks/999")).andExpect(status().isNotFound()).andExpect(jsonPath("$.error",containsString("999")));
 }
}