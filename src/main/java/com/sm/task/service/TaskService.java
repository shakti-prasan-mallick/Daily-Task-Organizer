package com.sm.task.service;

import com.sm.task.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    List<Task> tasks =new ArrayList<>();

    //create
    public Task saveTodo(Task task){
        tasks.add(task);
        return task;
    }
    //get all
    public List<Task> getAllTodo(){
        return tasks;
    }
    //get single
    public Task getSingleTodo(int todoId){
        Task task = tasks.stream().filter(t -> todoId == t.getId()).findAny().get();
        return task;
    }
    //update
    public Task updateTodo(Task task, int todoId){
        List<Task> collect = tasks.stream().map(t -> {
            if (t.getId() == todoId) {
                t.setTitle(task.getTitle());
                t.setContent(task.getContent());
                t.setStatus(task.getStatus());
                return t;
            } else {
                return t;
            }
        }).collect(Collectors.toList());
        tasks =collect;
        task.setId(todoId);
        return task;

    }
    //delete
    public void deleteTodo(int todoId){
        List<Task> newList = tasks.stream().filter(t -> todoId != t.getId()).collect(Collectors.toList());
        tasks =newList;
    }

}
