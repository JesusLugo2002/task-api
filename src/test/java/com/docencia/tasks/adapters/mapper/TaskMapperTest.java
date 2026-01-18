package com.docencia.tasks.adapters.mapper;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;

public class TaskMapperTest {

    private final TaskMapper mapper = TaskMapper.INSTANCE;

    @Test
    void testRequestToDomain() {
        TaskRequest request = new TaskRequest("T", "D", true);
        Task domain = mapper.toDomain(request);
        Assertions.assertEquals(request.getTitle(), domain.getTitle());
        Assertions.assertEquals(request.getDescription(), domain.getDescription());
        Assertions.assertTrue(domain.isCompleted());
    }

    @Test
    void testTaskToResponse() {
        Task task = new Task(1L, "T", "D", false);
        TaskResponse response = mapper.toResponse(task);
        Assertions.assertEquals(task.getId(), response.getId());
        Assertions.assertEquals(task.getTitle(), response.getTitle());
        Assertions.assertEquals(task.getDescription(), response.getDescription());
        Assertions.assertFalse(response.isCompleted());
    }

    @Test
    void testDomainToJpa() {
        Task task = new Task(1L, "T", "D", false);
        TaskJpaEntity jpa = mapper.toJpa(task);
        Assertions.assertEquals(task.getId(), jpa.getId());
        Assertions.assertEquals(task.getTitle(), jpa.getTitle());
        Assertions.assertEquals(task.getDescription(), jpa.getDescription());
        Assertions.assertFalse(jpa.isCompleted());
    }

    @Test
    void testJpaToDomain() {
        TaskJpaEntity jpa = new TaskJpaEntity(1L, "T", "D", false);
        Task task = mapper.toDomain(jpa);
        Assertions.assertEquals(jpa.getId(), task.getId());
        Assertions.assertEquals(jpa.getTitle(), task.getTitle());
        Assertions.assertEquals(jpa.getDescription(), task.getDescription());
        Assertions.assertFalse(task.isCompleted());
    }

    @Test
    void testUpdateDomainFromRequest() {
        Task task = new Task(1L, "T", "D", false);
        TaskRequest request = new TaskRequest("New title", "New description", false);
        mapper.updateDomainFromRequest(request, task);
        Assertions.assertEquals(1L, task.getId());
        Assertions.assertEquals("New title", task.getTitle());
        Assertions.assertEquals("New description", task.getDescription());
        Assertions.assertFalse(task.isCompleted());
    }

    @Test
    void testNullMappings() {
        TaskRequest request = null;
        TaskJpaEntity jpa = null;
        Assertions.assertNull(mapper.toDomain(request));
        Assertions.assertNull(mapper.toDomain(jpa));
        Assertions.assertNull(mapper.toJpa(null));
        Assertions.assertNull(mapper.toResponse(null));
    }

}
