package dot.sv.modules.projects.application;

import dot.sv.modules.projects.domain.Projects;
import dot.sv.modules.projects.domain.dto.CreateProjectRequest;
import dot.sv.modules.projects.domain.dto.ProjectResponse;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProjectMapper {

  public Projects toEntity(
      CreateProjectRequest dto) {

    Projects entity = new Projects();

    entity.name = dto.name();

    entity.description = dto.description();

    entity.startDate = dto.startDate();

    entity.endDate = dto.endDate();

    return entity;
  }

  public ProjectResponse toResponse(
      Projects entity) {

    return new ProjectResponse(
        entity.id,
        entity.name,
        entity.description);
  }
}
