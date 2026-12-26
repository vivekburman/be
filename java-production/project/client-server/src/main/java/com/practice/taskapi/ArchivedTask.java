package com.practice.taskapi;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "archived_tasks")
public class ArchivedTask {
    @Id
    private Long id;

    private String title;

    private Instant archivedAt;

    protected ArchivedTask() {
        // required by JPA
    }

    public ArchivedTask(Long id, String title) {
        this.id = id;
        this.title = title;
        this.archivedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Instant getArchivedAt() {
        return archivedAt;
    }
}
