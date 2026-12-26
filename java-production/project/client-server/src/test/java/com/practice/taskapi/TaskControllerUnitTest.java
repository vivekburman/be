package com.practice.taskapi;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * The base of the test pyramid for this app: many small, fast cases
 * against {@link TaskController} alone, with {@link TaskRepository}
 * mocked out via Mockito -- no Spring context, no database, no network.
 * Contrast with {@link TaskApiIntegrationTest}, which is slower, fewer in
 * number, and exercises the real HTTP -> controller -> database round
 * trip with Testcontainers. Most of a healthy test suite's cases should
 * look like this file, not that one: a mocked unit test runs in
 * milliseconds and fails for exactly one reason, while an integration
 * test is slower and can fail for reasons that have nothing to do with
 * the logic it's meant to check (a slow container, a port clash) -- the
 * roadmap's "test pyramid... and why you want mostly the former."
 */
@ExtendWith(MockitoExtension.class)
class TaskControllerUnitTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskController controller;

    @BeforeEach
    void setUpRequestContext() {
        // create() builds its Location header via
        // ServletUriComponentsBuilder.fromCurrentRequest(), which reads
        // RequestContextHolder -- normally populated by Spring MVC's
        // DispatcherServlet while handling a real request. A pure
        // Mockito unit test never goes through DispatcherServlet, so
        // without this, create() throws IllegalStateException. A
        // MockHttpServletRequest stands in for the real one.
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(new MockHttpServletRequest()));
    }

    @AfterEach
    void clearRequestContext() {
        RequestContextHolder.resetRequestAttributes();
    }

    @Test
    void getAll_returnsEverythingFromRepository() {
        List<Task> tasks = List.of(new Task("a", false), new Task("b", true));
        when(repository.findAll()).thenReturn(tasks);

        assertThat(controller.getAll()).isEqualTo(tasks);
    }

    @ParameterizedTest
    @ValueSource(longs = {1L, 999L, Long.MAX_VALUE})
    void getOne_missing_returns404(long id) {
        when(repository.findById(id)).thenReturn(Optional.empty());

        ResponseEntity<Task> response = controller.getOne(id);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void getOne_found_returns200WithBody() {
        Task task = new Task("water the plants", false);
        when(repository.findById(5L)).thenReturn(Optional.of(task));

        ResponseEntity<Task> response = controller.getOne(5L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isSameAs(task);
    }

    @Test
    void create_savesANewTaskAndReturns201() {
        when(repository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Task> response = controller.create(new TaskRequest("new task", false));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getTitle()).isEqualTo("new task");
        verify(repository).save(any(Task.class));
    }

    @ParameterizedTest
    @ValueSource(longs = {1L, 42L, 100L})
    void update_missing_returns404AndNeverSaves(long id) {
        when(repository.findById(id)).thenReturn(Optional.empty());

        ResponseEntity<Task> response = controller.update(id, new TaskRequest("x", false));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        verify(repository, never()).save(any());
    }

    @Test
    void update_found_updatesFieldsAndSaves() {
        Task existing = new Task("old title", false);
        when(repository.findById(7L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        ResponseEntity<Task> response = controller.update(7L, new TaskRequest("new title", true));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(existing.getTitle()).isEqualTo("new title");
        assertThat(existing.isDone()).isTrue();
        verify(repository).save(existing);
    }

    @Test
    void delete_missing_returns404AndNeverDeletes() {
        when(repository.existsById(3L)).thenReturn(false);

        ResponseEntity<Void> response = controller.delete(3L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        verify(repository, never()).deleteById(any());
    }

    @Test
    void delete_found_deletesAndReturns204() {
        when(repository.existsById(9L)).thenReturn(true);

        ResponseEntity<Void> response = controller.delete(9L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(repository).deleteById(9L);
    }
}
