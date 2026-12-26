package com.practice.taskapi;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Stands in for a real outbound call to another service -- an
 * audit/notification webhook told whenever a task is archived -- without
 * actually needing one running. The roadmap's practice task: "wrap any
 * outbound call (even a fake one) with a retry + circuit breaker via
 * Resilience4j." Fails randomly about 40% of the time so {@code @Retry}
 * and {@code @CircuitBreaker}'s behavior is visible in the logs, not just
 * theoretical.
 *
 * <p>{@code resilience4j.retry.instances.auditService} and
 * {@code resilience4j.circuitbreaker.instances.auditService} in
 * {@code application.yml} configure how many attempts, how long between
 * them, and how many failures in a row open the circuit (after which
 * calls fail immediately without even trying, for a cooldown period --
 * protecting a struggling downstream service from being hammered further,
 * and this service from piling up slow failing calls of its own).
 */
@Component
public class AuditServiceClient {
    private static final Logger log = LoggerFactory.getLogger(AuditServiceClient.class);

    @Retry(name = "auditService")
    @CircuitBreaker(name = "auditService", fallbackMethod = "notifyArchivedFallback")
    public void notifyArchived(long taskId) {
        if (ThreadLocalRandom.current().nextInt(100) < 40) {
            throw new RuntimeException("Simulated failure calling audit service for task " + taskId);
        }
        log.info("Notified audit service: task {} archived", taskId);
    }

    // Resilience4j calls this with the same arguments plus the exception
    // that exhausted every retry attempt (or the open-circuit exception
    // if the circuit was already open) -- same signature, one extra
    // trailing Throwable. Swallowing it here means an audit-service
    // outage never breaks archiving itself, the thing this call is only
    // a side effect of.
    private void notifyArchivedFallback(long taskId, Throwable t) {
        log.warn("Audit service unavailable after retries, giving up for task {}: {}", taskId, t.getMessage());
    }
}
