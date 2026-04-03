package com.example.crudapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    private Boolean status;

    // Constructors
    public Task() {}

    public Task(String title, Boolean status) {
        this.title = title;
        this.status = status;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
}