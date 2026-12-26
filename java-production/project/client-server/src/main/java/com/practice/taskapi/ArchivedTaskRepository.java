package com.practice.taskapi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArchivedTaskRepository extends JpaRepository<ArchivedTask, Long> {
}
