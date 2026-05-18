package dot.sv.core.shared.base.domain;

import java.util.Optional;

import dot.sv.core.shared.base.domain.pagination.PageRequest;
import dot.sv.core.shared.base.domain.pagination.PageResponse;

public interface BaseRepository<T extends BaseEntity, Id> {

    PageResponse<T> find(
            PageRequest request);

    Optional<T> findOneById(
            Id id);

    T create(
            T entity);

    T update(
            T entity);

    void remove(
            Id id);
}
