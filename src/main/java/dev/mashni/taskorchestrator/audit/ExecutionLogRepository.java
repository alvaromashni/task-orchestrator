package dev.mashni.taskorchestrator.audit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExecutionLogRepository extends JpaRepository<ExecutionLog, UUID> {
    List<ExecutionLog> findByPipelineId(UUID pipelineId);
    List<ExecutionLog> findByTaskId(UUID taskId);
}