package dot.sv.modules.stages.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import dot.sv.core.emuns.StageStatus;
import dot.sv.modules.projects.domain.Projects;

public record StageResponse(UUID id,
        Projects projects,
        String name,
        Integer orderSequence,
        LocalDate startDate,
        LocalDate estimatedEndDate,
        BigDecimal estimatedBudget,
        StageStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {

}
