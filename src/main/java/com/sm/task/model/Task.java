package com.sm.task.model;

import java.util.Date;

public class Task {
    private Integer id;
    private String title;
    private String content;
    private String status;
    private Date addedDate;
    private Date todoDate;

    public Task(Date addedDate, String content, Integer id, String status, String title, Date todoDate) {
        this.addedDate = addedDate;
        this.content = content;
        this.id = id;
        this.status = status;
        this.title = title;
        this.todoDate = todoDate;
    }

    public Task() {
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getTodoDate() {
        return todoDate;
    }

    public void setTodoDate(Date todoDate) {
        this.todoDate = todoDate;
    }
}
