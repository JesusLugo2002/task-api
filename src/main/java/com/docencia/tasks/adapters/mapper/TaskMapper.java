package com.docencia.tasks.adapters.mapper;

import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {

  TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

  /**
   * Transform a TaskRequest into Task.
   * 
   * @param request - Request to transform.
   * @return Task transformed.
   */
  @Mapping(target = "id", ignore = true)
  Task toDomain(TaskRequest request);

  /**
   * Transform a Task into TaskResponse.
   * 
   * @param task - Task to transform.
   * @return TaskResponse transformed.
   */
  TaskResponse toResponse(Task task);

  /**
   * Transform a Task into TaskJpaEntity.
   * 
   * @param task - Task to transform.
   * @return TaskJpaEntity transformed.
   */
  TaskJpaEntity toJpa(Task task);

  /**
   * Transform a TaskJpaEntity into Task.
   * 
   * @param entity - TaskJpaEntity to transform.
   * @return Task transformed.
   */
  Task toDomain(TaskJpaEntity entity);

  /**
   * Update a task with data from a task request.
   * 
   * @param request - Task request to extract data.
   * @param task    - Task to update
   */
  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  void updateDomainFromRequest(TaskRequest request, @MappingTarget Task task);
}
