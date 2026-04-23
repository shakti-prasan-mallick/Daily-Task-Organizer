package com.sm.task.controller;


import com.sm.task.model.Task;
import com.sm.task.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/task")
public class TaskController {



    @Autowired
    private TaskService taskService;

    Random random=new Random();


    @PostMapping
    public ResponseEntity<Task> saveTodoHandler(@RequestBody Task task){
        int id= random.nextInt(99);
        task.setId(id);
   Date currentDate=new Date();
    task.setAddedDate(currentDate);
        Task task1 = taskService.saveTodo(task);
        System.out.println(task1);
        return new ResponseEntity<>(task1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTodoHandler(){
        List<Task> allTask = taskService.getAllTodo();
        return new ResponseEntity<>(allTask,HttpStatus.FOUND);
    }

    @GetMapping("/{todoId}")
    public ResponseEntity<Task> getTodoHandler(@PathVariable int todoId){
        Task singleTask = taskService.getSingleTodo(todoId);
        return new ResponseEntity<>(singleTask,HttpStatus.FOUND);
    }
    @PutMapping("/{todoId}")
    public ResponseEntity<Task> updateTodoHandler(@RequestBody Task task, @PathVariable int todoId){
        Task updatedTask = taskService.updateTodo(task, todoId);
        return new ResponseEntity<>(updatedTask,HttpStatus.CREATED);
    }
    @DeleteMapping("/{todoId}")
    public ResponseEntity<String> deleteTodoHandler(@PathVariable int todoId){
        taskService.deleteTodo(todoId);
        return new ResponseEntity<>("delete successfully",HttpStatus.OK);
    }
}
