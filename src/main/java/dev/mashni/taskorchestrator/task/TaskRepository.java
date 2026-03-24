package dev.mashni.taskorchestrator.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByPipelineId(UUID pipelineId);
    List<Task> findByPipelineIdAndStatus(UUID pipelineId, TaskStatus status);
}
