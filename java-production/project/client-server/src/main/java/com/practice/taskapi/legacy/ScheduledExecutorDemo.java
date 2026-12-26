package com.practice.taskapi.legacy;

import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Stage 6's "before Spring's {@code @Scheduled}" step: in-process periodic
 * scheduling with nothing but the JDK's {@link ScheduledExecutorService}.
 * Standalone {@code main}, not part of the Spring Boot app.
 *
 * <p>Contrasts the two scheduling methods {@code @Scheduled} itself offers
 * (as {@code fixedRate}/{@code fixedDelay} attributes):
 * <ul>
 *   <li>{@code scheduleAtFixedRate} -- the next run is clocked from the
 *       <em>start</em> of the previous one, every {@code period}. If a run
 *       takes longer than {@code period}, the next fires immediately after
 *       it finishes (no overlap on a single-thread executor, but the
 *       schedule "catches up" rather than drifting).
 *   <li>{@code scheduleWithFixedDelay} -- the next run is clocked from the
 *       <em>end</em> of the previous one, so the delay is always between
 *       runs regardless of how long each took. This is the safer default
 *       for a job that might occasionally run long, which is why
 *       {@link com.practice.taskapi.TaskArchiver} uses {@code fixedDelay}.
 * </ul>
 */
public class ScheduledExecutorDemo {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService fixedRateScheduler = Executors.newSingleThreadScheduledExecutor();
        fixedRateScheduler.scheduleAtFixedRate(() ->
                System.out.println("[fixedRate] tick at " + Instant.now()), 0, 1, TimeUnit.SECONDS);
        Thread.sleep(3500);
        fixedRateScheduler.shutdown();
        fixedRateScheduler.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Stopped fixedRate demo after ~3 ticks");

        ScheduledExecutorService fixedDelayScheduler = Executors.newSingleThreadScheduledExecutor();
        fixedDelayScheduler.scheduleWithFixedDelay(() ->
                System.out.println("[fixedDelay] tick at " + Instant.now()), 0, 1, TimeUnit.SECONDS);
        Thread.sleep(3500);
        fixedDelayScheduler.shutdown();
        fixedDelayScheduler.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Stopped fixedDelay demo after ~3 ticks");
    }
}
