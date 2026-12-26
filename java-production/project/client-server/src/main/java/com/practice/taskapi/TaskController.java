package com.practice.taskapi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * API design notes (the roadmap's "resource naming, idempotency, status
 * codes, versioning" bullet, made concrete):
 *
 * <ul>
 *   <li><b>Resource naming:</b> {@code /tasks}, a plural noun, not a verb
 *       like {@code /getTasks} -- the HTTP method already says what to do.
 *   <li><b>Versioning:</b> {@code /api/v1} in the path. A breaking shape
 *       change later gets {@code /api/v2} rather than breaking existing
 *       clients of v1.
 *   <li><b>Status codes:</b> 200 for a successful GET/PUT, 201 (with a
 *       {@code Location} header pointing at the new resource) for a
 *       successful POST, 204 for a successful DELETE with no body, 404 for
 *       anything targeting a task id that doesn't exist.
 *   <li><b>Idempotency:</b> GET/PUT/DELETE are idempotent -- repeating the
 *       same PUT or DELETE leaves the system in the same state as doing it
 *       once (a second DELETE just gets a 404, which is still the same
 *       "gone" end state). POST is <em>not</em> idempotent -- every POST
 *       creates a new task with a new id, even with an identical body.
 * </ul>
 *
 * <p>Since Stage 5, {@code store} is a real database (see
 * {@link TaskRepository}) via Spring Data JPA, not the in-memory map Stage
 * 4 used. {@code @Transactional} on the mutating endpoints means each one
 * runs as a single database transaction, committed if the method returns
 * normally and rolled back if it throws.
 *
 * <p>Since Stage 7, every log line below goes through SLF4J (never
 * {@code println}): {@code application.yml}'s {@code logging.level}
 * controls what actually gets emitted per profile (DEBUG in dev, INFO in
 * prod), and {@link CorrelationIdFilter} tags every line from a given
 * request with the same correlation id.
 */
@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Task> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getOne(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> {
                    log.debug("Task {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Task> create(@RequestBody TaskRequest request) {
        Task created = repository.save(new Task(request.title(), false));
        log.info("Created task {}", created.getId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody TaskRequest request) {
        return repository.findById(id)
                .map(task -> {
                    task.setTitle(request.title());
                    task.setDone(request.done());
                    log.info("Updated task {}", id);
                    return ResponseEntity.ok(repository.save(task));
                })
                .orElseGet(() -> {
                    log.warn("Update requested for missing task {}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            log.warn("Delete requested for missing task {}", id);
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        log.info("Deleted task {}", id);
        return ResponseEntity.noContent().build();
    }
}
