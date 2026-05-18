package dot.sv.modules.projects.application;

import java.util.UUID;

import dot.sv.core.shared.base.application.BaseService;
import dot.sv.modules.projects.domain.Projects;
import dot.sv.modules.projects.domain.dto.CreateProjectRequest;
import dot.sv.modules.projects.domain.dto.ProjectResponse;
import dot.sv.modules.projects.infra.ProjectInfraestructure;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProjectService extends BaseService<Projects, UUID, ProjectInfraestructure> {

  @Inject
  private ProjectMapper mapper;

  public ProjectResponse create(
      CreateProjectRequest request) {

    Projects entity = mapper.toEntity(request);

    entity = repository.create(entity);

    return mapper.toResponse(
        entity);
  }

}
