package dot.sv.modules.stages.domain;

import java.util.List;
import java.util.UUID;

import dot.sv.core.shared.base.domain.BaseRepository;
import dot.sv.core.shared.base.domain.pagination.PageResponse;

public interface StageRepository extends BaseRepository<Stages, UUID> {
  PageResponse<Stages> findIncluded();

  List<Stages> findByProjectId(UUID projectId);
}
