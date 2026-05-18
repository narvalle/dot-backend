package dot.sv.modules.stages.application;

import dot.sv.modules.projects.domain.Projects;
import dot.sv.modules.stages.domain.Stages;
import dot.sv.modules.stages.domain.dto.CreateStageRequest;
import dot.sv.modules.stages.domain.dto.StageResponse;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class StageMapper {

  public Stages toEntity(
      CreateStageRequest dto) {

    Stages entity = new Stages();

    entity.name = dto.name();

    Projects project = new Projects();
    project.id = dto.projectId();

    entity.project = project;

    entity.startDate = dto.startDate();

    entity.estimatedEndDate = dto.estimatedEndDate();

    entity.estimatedBudget = dto.estimatedBudget();
    entity.status = dto.status();

    return entity;
  }

  public StageResponse toResponse(
      Stages entity) {

    return new StageResponse(
        entity.id,
        entity.project,
        entity.name,
        entity.orderSequence,
        entity.startDate, entity.estimatedEndDate,
        entity.estimatedBudget,
        entity.status,
        entity.createdAt,
        entity.updatedAt);
  }
}
