package dot.sv.core.shared.base.infraestructure;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Page;
import jakarta.transaction.Transactional;

import java.util.Optional;

import dot.sv.core.shared.base.domain.BaseEntity;
import dot.sv.core.shared.base.domain.BaseRepository;
import dot.sv.core.shared.base.domain.pagination.Metadata;
import dot.sv.core.shared.base.domain.pagination.PageRequest;
import dot.sv.core.shared.base.domain.pagination.PageResponse;

public abstract class BaseInfraestructure<TEntity extends BaseEntity, Id>
                implements BaseRepository<TEntity, Id>, PanacheRepositoryBase<TEntity, Id> {

        @Override
        public PageResponse<TEntity> find(
                        PageRequest request) {

                var query = find("isActive", true);

                long count = query.count();

                var items = query
                                .page(
                                                Page.of(
                                                                (request.offset() - 1) * request.limit(),
                                                                request.limit()))
                                .list();

                return new PageResponse<>(
                                items,
                                new Metadata(count));
        }

        @Override
        public Optional<TEntity> findOneById(
                        Id id) {

                return findByIdOptional(
                                id);
        }

        @Transactional
        @Override
        public TEntity create(
                        TEntity entity) {

                persist(entity);

                return entity;
        }

        @Transactional
        @Override
        public TEntity update(
                        TEntity entity) {

                return getEntityManager()
                                .merge(entity);
        }

        @Transactional
        public void remove(
                        Id id) {
                var entity = findByIdOptional(id)
                                .orElseThrow(
                                                () -> new RuntimeException(
                                                                "Entity not found"));

                entity.isActive = false;

                persistAndFlush(entity);
        }
}