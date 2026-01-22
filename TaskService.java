package org.ust.todo.service;

import jakarta.persistence.Id;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.ust.todo.exception.ResourceNotFoundException;
import org.ust.todo.model.Task;
import org.ust.todo.repository.TaskRepository;

import javax.naming.Name;
import java.time.LocalDate;
import java.util.List;
@Service
public class TaskService {

    public TaskRepository taskRepository;

    private TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public Task saveTask(Task task){
        return taskRepository.save(task);
    }

    public List<Task> getTask(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Integer id){
        return taskRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException( "task With id:" + id + "Not found")) ;
    }

    public List<Task> getTaskDueDate(){
        LocalDate DueDate = LocalDate.now();
        return taskRepository.findByDueDate(DueDate);
    }

    public Task updateTask(int id,Task task) {
        Task existing = getTaskById(id);
        if(task.getName() != null){
            existing.setName(task.getName());
        }
        if(task.getDescription() != null){
            existing.setDescription(task.getDescription());
        }
        if(task.getDueDate() != null){
            existing.setDueDate(task.getDueDate());
        }
        return taskRepository.save(existing);}

    public void deleteTask(int id){
         taskRepository.deleteById(id);
    }

    public List<Task> getTaskDueDate(LocalDate dateToSearch){
        return taskRepository.findByDueDate(dateToSearch);
    }

    public List<Task> getTaskByName(String name){
        return taskRepository.findTaskByNameContaining(name);
    }




}
