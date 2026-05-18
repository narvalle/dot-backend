package dot.sv.modules.stages.application;

import java.util.List;
import java.util.UUID;

import dot.sv.core.shared.base.application.BaseService;
import dot.sv.core.shared.base.domain.pagination.PageResponse;
import dot.sv.modules.stages.domain.StageRepository;
import dot.sv.modules.stages.domain.Stages;
import dot.sv.modules.stages.domain.dto.CreateStageRequest;
import dot.sv.modules.stages.domain.dto.StageResponse;
import dot.sv.modules.stages.infra.StageInfraestructure;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class StageService extends BaseService<Stages, UUID, StageInfraestructure> implements StageRepository {

  @Inject
  private StageMapper mapper;

  public StageResponse create(
      CreateStageRequest request) {

    Stages entity = mapper.toEntity(request);

    entity = repository.create(entity);

    return mapper.toResponse(
        entity);
  }

  @Override
  public PageResponse<Stages> findIncluded() {
    return repository.findIncluded();

  }

  @Override
  public List<Stages> findByProjectId(UUID projectId) {
    return repository.findByProjectId(projectId);
  }
}
