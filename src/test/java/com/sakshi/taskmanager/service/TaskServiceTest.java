package com.sakshi.taskmanager.service;

import com.sakshi.taskmanager.dto.TaskRequest;
import com.sakshi.taskmanager.entity.Task;
import com.sakshi.taskmanager.exception.TaskNotFoundException;
import com.sakshi.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task existingTask;

    @BeforeEach
    void setUp() {
        existingTask = new Task();
        existingTask.setId(1L);
        existingTask.setTitle("Write unit tests");
        existingTask.setCompleted(false);
    }

    @Test
    void findByIdReturnsTaskWhenPresent() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(existingTask));

        Task result = taskService.findById(1L);

        assertThat(result.getTitle()).isEqualTo("Write unit tests");
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.findById(99L))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void createSavesTaskBuiltFromRequest() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Ship feature");
        request.setDescription("Deploy to prod");
        request.setCompleted(false);

        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task result = taskService.create(request);

        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(captor.capture());
        assertThat(captor.getValue().getTitle()).isEqualTo("Ship feature");
        assertThat(result.getTitle()).isEqualTo("Ship feature");
    }

    @Test
    void updateThrowsWhenTaskMissing() {
        when(taskRepository.findById(5L)).thenReturn(Optional.empty());

        TaskRequest request = new TaskRequest();
        request.setTitle("Updated title");

        assertThatThrownBy(() -> taskService.update(5L, request))
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository, never()).save(any());
    }

    @Test
    void deleteRemovesExistingTask() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(existingTask));

        taskService.delete(1L);

        verify(taskRepository).delete(existingTask);
    }

    @Test
    void findByCompletedDelegatesToRepository() {
        when(taskRepository.findByCompleted(true)).thenReturn(List.of(existingTask));

        List<Task> result = taskService.findByCompleted(true);

        assertThat(result).hasSize(1);
        verify(taskRepository).findByCompleted(true);
    }
}
