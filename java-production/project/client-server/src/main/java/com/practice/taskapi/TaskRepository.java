package com.practice.taskapi;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA generates the implementation of this interface at
 * startup -- {@code save}, {@code findById}, {@code findAll},
 * {@code deleteById} and friends come from {@link JpaRepository} with no
 * code of our own, on top of connections drawn from the HikariCP pool
 * Spring Boot wires up automatically. {@code findByDoneTrue} is a derived
 * query method: Spring Data parses the method name into a
 * {@code WHERE done = true} query, no SQL or JPQL to write.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDoneTrue();
}
