package dot.sv.modules.stages.infra;

import java.util.List;
import java.util.UUID;

import dot.sv.core.shared.base.domain.pagination.Metadata;
import dot.sv.core.shared.base.domain.pagination.PageResponse;
import dot.sv.core.shared.base.infraestructure.BaseInfraestructure;
import dot.sv.modules.stages.domain.StageRepository;
import dot.sv.modules.stages.domain.Stages;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class StageInfraestructure extends BaseInfraestructure<Stages, UUID> implements StageRepository {

  @Override
  public PageResponse<Stages> findIncluded() {
    final List<Stages> items = find("""
            select s
            from stages s
            join fetch s.project
            where s.isActive = true
            order by orderSequence desc
        """)
        .list();

    return new PageResponse<>(
        items,
        new Metadata(items.size()));
  }

  @Override
  public List<Stages> findByProjectId(UUID projectId) {
    return find("""
        select s
        from Stages s
        where s.project.id = ?1
        and s.isActive = true
        """,
        projectId).list();
  }

  @Override
  @Transactional
  public Stages create(Stages entity) {
    if (entity.project == null) {
      return entity;
    }

    Integer nextSequence = find("""
        select coalesce(
            max(orderSequence),
            0
        )
        from Stages
        where project.id = ?1
        and isActive = true
        """,
        entity.project.id)
        .project(Integer.class)
        .firstResult();

    entity.orderSequence = nextSequence + 1;

    persistAndFlush(entity);

    return entity;

  }

}
