package dot.sv.core.shared.base.application;

import java.util.Optional;

import dot.sv.core.shared.base.domain.BaseEntity;
import dot.sv.core.shared.base.domain.BaseRepository;
import dot.sv.core.shared.base.domain.pagination.PageRequest;
import dot.sv.core.shared.base.domain.pagination.PageResponse;
import jakarta.inject.Inject;

public abstract class BaseService<TEntity extends BaseEntity, Id, Repository extends BaseRepository<TEntity, Id>>
    implements BaseRepository<TEntity, Id> {

  @Inject
  protected Repository repository;

  @Override
  public PageResponse<TEntity> find(
      PageRequest request) {

    return repository.find(
        request);
  }

  @Override
  public Optional<TEntity> findOneById(Id id) {
    return repository.findOneById(id);
  }

  @Override
  public TEntity create(TEntity entity) {
    return repository.create(entity);
  }

  @Override
  public TEntity update(TEntity entity) {
    return repository.update(entity);
  }

  @Override
  public void remove(Id id) {
    repository.remove(id);
  }
}
