package dot.sv.modules.stages.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import dot.sv.core.emuns.StageStatus;

public record CreateStageRequest(UUID projectId,
                String name,
                LocalDate startDate,
                LocalDate estimatedEndDate,
                BigDecimal estimatedBudget,
                StageStatus status) {

}
