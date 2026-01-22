package org.ust.todo.api;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchProfiles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.ust.todo.model.Task;
import org.ust.todo.service.TaskService;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/Task")
public class TaskController {

    private TaskService service;

    public TaskService getService(){
        return service;
    }

    public TaskController(TaskService service){ this.service = service; }

    @GetMapping
    public List<Task> getAllTask(){
        return service.getTask();
    }

    @PostMapping
    public Task addTask(@RequestBody Task task){
        return service.saveTask(task);
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable int id){
        return service.getTaskById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable int id){
        service.deleteTask(id);
    }

    @GetMapping("/{DueDate}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public List<Task> getTaskWithDueDate(@PathVariable LocalDate DueDate){ return  service.getTaskDueDate();}

    @GetMapping("/search/{date}") // Changed path slightly to avoid conflict
    public List<Task> getTaskWithDueDateFrom(@PathVariable LocalDate date){
        return service.getTaskDueDate(date); // Pass the date to the service
    }

    @PatchMapping("/{id}")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public Task updateTask(@PathVariable int id,@RequestBody Task task){
        return service.updateTask(id, task);
    }

    @GetMapping("/{name}")
    public List<Task> getTaskByName(@PathVariable String name){
        return  service.getTaskByName(name);
    }


}
