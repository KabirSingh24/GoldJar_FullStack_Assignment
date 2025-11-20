package com.example.crudApi.service;


import com.example.crudApi.model.Task;
import com.example.crudApi.repo.TaskRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    public final TaskRepo taskRepo;

    public List<Task> getAllTasks(){
        return taskRepo.findAll();
    }

    public Task createTask(Task task){
        Task currTask=Task.builder()
                .task(task.getTask())
                .createdAt(new Date(System.currentTimeMillis()))
                .build();
        return taskRepo.save(currTask);
    }

    public Task updateTask(String id,Task task){
        Task currTask=taskRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Task Not Found Create Task"));
        currTask.setTask(task.getTask());
        currTask.setStatus(task.getStatus() != null ? task.getStatus() : "Not Done");
        return taskRepo.save(currTask);
    }

    public String deleteTask(String id){
        taskRepo.deleteById(id);
        return "Task Deleted";
    }


}