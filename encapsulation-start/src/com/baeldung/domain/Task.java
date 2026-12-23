package com.baeldung.domain;

public class Task {
    public String description;
    public boolean completed;
    public int workedHours;

    public Task(String description) {
        this.description = description != null ? description : "";
        this.completed = false;
        this.workedHours = 0;
    }
}
