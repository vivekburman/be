package com.practice.taskapi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Periodically moves completed ({@code done = true}) tasks out of
 * {@code tasks} and into {@code archived_tasks}. The roadmap's practice
 * task: "a job that runs every N seconds and ... archives completed
 * tasks ... with safeguards against overlapping runs."
 *
 * <p>Two different overlap problems, two different guards:
 * <ul>
 *   <li><b>Within one instance:</b> {@code fixedDelay} (not
 *       {@code fixedRate}) already waits for one run to finish before
 *       scheduling the next, so a single instance can never overlap
 *       itself. The {@link #running} flag on top of that is defensive and
 *       generalizes to a cron-expression trigger, where a run that takes
 *       longer than the interval between firings genuinely can overlap.
 *   <li><b>Across instances:</b> a real deployment runs more than one copy
 *       of this app, each with its own {@code fixedDelay} timer, so
 *       in-process guards alone don't stop two instances from archiving
 *       the same tasks at once. {@code pg_try_advisory_xact_lock} asks
 *       Postgres itself for a lock scoped to the current transaction (it
 *       releases automatically on commit or rollback, so there's no
 *       separate unlock call, and no risk of leaking a lock if the method
 *       throws) -- only one instance's attempt acquires it; the rest see
 *       {@code false} and skip this run.
 * </ul>
 *
 * <p>Disabled during tests via {@code app.scheduling.enabled=false} in
 * {@code src/test/resources/application.properties} -- see that file's
 * comment for why.
 */
@Component
@ConditionalOnProperty(name = "app.scheduling.enabled", havingValue = "true", matchIfMissing = true)
public class TaskArchiver {
    private static final Logger log = LoggerFactory.getLogger(TaskArchiver.class);
    private static final long ARCHIVE_JOB_LOCK_KEY = 42;

    private final TaskRepository taskRepository;
    private final ArchivedTaskRepository archivedTaskRepository;
    private final JdbcTemplate jdbcTemplate;
    private final AuditServiceClient auditServiceClient;
    private final AtomicBoolean running = new AtomicBoolean(false);

    public TaskArchiver(TaskRepository taskRepository, ArchivedTaskRepository archivedTaskRepository,
                         JdbcTemplate jdbcTemplate, AuditServiceClient auditServiceClient) {
        this.taskRepository = taskRepository;
        this.archivedTaskRepository = archivedTaskRepository;
        this.jdbcTemplate = jdbcTemplate;
        this.auditServiceClient = auditServiceClient;
    }

    // Spring also supports cron expressions, e.g. @Scheduled(cron = "0 0 * * * *")
    // for "on the hour, every hour". fixedDelay (milliseconds since the
    // previous run ENDED) suits this job better than a cron expression:
    // it's a steady background sweep, not something tied to a wall-clock
    // time of day.
    @Scheduled(fixedDelay = 10_000)
    @Transactional
    public void archiveCompletedTasks() {
        if (!running.compareAndSet(false, true)) {
            log.info("Archive job already running in this instance, skipping this trigger");
            return;
        }
        try {
            Boolean acquired = jdbcTemplate.queryForObject(
                    "SELECT pg_try_advisory_xact_lock(?)", Boolean.class, ARCHIVE_JOB_LOCK_KEY);
            if (!Boolean.TRUE.equals(acquired)) {
                log.info("Another instance holds the archive job lock, skipping this trigger");
                return;
            }

            List<Task> completed = taskRepository.findByDoneTrue();
            for (Task task : completed) {
                archivedTaskRepository.save(new ArchivedTask(task.getId(), task.getTitle()));
                taskRepository.delete(task);
                // A fake outbound call (see AuditServiceClient's doc
                // comment) wrapped in @Retry + @CircuitBreaker -- its own
                // failures are swallowed by its fallback method, so a
                // flaky or down audit service never breaks archiving.
                auditServiceClient.notifyArchived(task.getId());
            }
            if (!completed.isEmpty()) {
                log.info("Archived {} completed task(s)", completed.size());
            }
        } finally {
            running.set(false);
        }
    }
}
