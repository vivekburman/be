package com.practice.taskapi;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The top of the test pyramid for this app: slower, fewer in number, and
 * exercising the real stack end to end -- real HTTP (random port), a real
 * Spring context, and a real Postgres, instead of the mocked
 * {@link TaskRepository} that {@link TaskControllerUnitTest}'s many fast
 * cases use. This is also the roadmap's practice task: "an integration
 * test using Testcontainers that verifies the full HTTP -> DB round trip."
 *
 * <p>{@code postgres} is a disposable, ephemeral Postgres container --
 * started fresh for this test run and discarded after, on a random port
 * Testcontainers picks itself -- not the long-lived
 * {@code docker-compose.yml} instance a developer runs by hand (see that
 * file and {@code JdbcRawDemo} for manual, interactive use). The
 * {@code @ServiceConnection} annotation wires the Spring context's
 * {@code DataSource} straight to this container -- no manual
 * {@code @DynamicPropertySource} block of datasource URL/username/password
 * overrides needed. Flyway then runs its real migrations against it on
 * startup, same as any other environment, so this test exercises the
 * actual schema, not a stand-in.
 *
 * <p>Tests share one created task's id across methods (in creation order,
 * via {@code @TestMethodOrder}), walking the task through its whole
 * lifecycle: create, read, update, delete, then confirm it's gone.
 *
 * <p>{@code app.scheduling.enabled=false} turns off {@link TaskArchiver}
 * for this test run: its {@code fixedDelay} is measured in seconds, these
 * tests run in well under one, and there's no interval that's both fast
 * enough not to slow the build and guaranteed not to race a test -- so
 * rather than rely on timing, the scheduler is disabled outright. This
 * loses no coverage: TaskArchiver has no behavior beyond calling
 * TaskRepository/ArchivedTaskRepository methods already exercised here.
 */
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = "app.scheduling.enabled=false")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TaskApiIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");

    @Autowired
    private TestRestTemplate rest;

    private static Long createdId;

    @Test
    @Order(1)
    void createTask_returns201WithLocation() {
        TaskRequest request = new TaskRequest("Buy milk", false);
        ResponseEntity<Task> response = rest.postForEntity("/api/v1/tasks", request, Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getHeaders().getLocation()).isNotNull();
        Task created = response.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Buy milk");
        assertThat(created.isDone()).isFalse();
        createdId = created.getId();
    }

    @Test
    @Order(2)
    void getAll_includesCreatedTask() {
        ResponseEntity<Task[]> response = rest.getForEntity("/api/v1/tasks", Task[].class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(List.of(response.getBody())).extracting(Task::getId).contains(createdId);
    }

    @Test
    @Order(3)
    void getOne_returnsTask() {
        ResponseEntity<Task> response = rest.getForEntity("/api/v1/tasks/" + createdId, Task.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getTitle()).isEqualTo("Buy milk");
    }

    @Test
    @Order(4)
    void getOne_missing_returns404() {
        ResponseEntity<Task> response = rest.getForEntity("/api/v1/tasks/999999", Task.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @Order(5)
    void update_returns200WithUpdatedFields() {
        TaskRequest request = new TaskRequest("Buy almond milk", true);
        HttpEntity<TaskRequest> entity = new HttpEntity<>(request);
        ResponseEntity<Task> response = rest.exchange(
                "/api/v1/tasks/" + createdId, HttpMethod.PUT, entity, Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getTitle()).isEqualTo("Buy almond milk");
        assertThat(response.getBody().isDone()).isTrue();
    }

    @Test
    @Order(6)
    void update_missing_returns404() {
        TaskRequest request = new TaskRequest("Nope", false);
        HttpEntity<TaskRequest> entity = new HttpEntity<>(request);
        ResponseEntity<Task> response = rest.exchange(
                "/api/v1/tasks/999999", HttpMethod.PUT, entity, Task.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @Order(7)
    void delete_returns204_thenGetReturns404() {
        ResponseEntity<Void> deleteResponse = rest.exchange(
                "/api/v1/tasks/" + createdId, HttpMethod.DELETE, null, Void.class);
        assertThat(deleteResponse.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        ResponseEntity<Task> getResponse = rest.getForEntity("/api/v1/tasks/" + createdId, Task.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @Order(8)
    void delete_missing_returns404() {
        ResponseEntity<Void> response = rest.exchange(
                "/api/v1/tasks/999999", HttpMethod.DELETE, null, Void.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
