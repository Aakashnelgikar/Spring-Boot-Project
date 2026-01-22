package org.ust.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.ust.todo.model.Task;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    List<Task> findByDueDate(LocalDate date);


    List<Task> findTaskByNameContaining(String name);
}
