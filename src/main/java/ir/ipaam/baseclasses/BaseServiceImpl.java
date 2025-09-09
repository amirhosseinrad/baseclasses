package ir.ipaam.baseclasses;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Generic base service implementation with exception handling.
 *
 * @param <E> Entity type
 * @param <D> DTO type
 * @param <R> Repository type
 */
@Transactional
public abstract class BaseServiceImpl<E extends BaseEntity, D,
        R extends BaseRepository<E, UUID> & JpaSpecificationExecutor<E>>
        implements BaseService<D> {

    protected final R repository;

    protected BaseServiceImpl(R repository) {
        this.repository = repository;
    }

    /** Subclasses must define entity ↔ DTO mapping */
    protected abstract E toEntity(D dto);

    protected abstract D toDto(E entity);

    @Override
    public D save(D dto) throws ServiceException {
        try {
            E entity = toEntity(dto);
            E saved = repository.save(entity);
            return toDto(saved);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateEntityException("Entity already exists", ex);
        } catch (Exception ex) {
            throw new ServiceException("Error saving entity", ex);
        }
    }

    @Override
    public Optional<D> findById(UUID id) throws ServiceException {
        try {
            return repository.findById(id).map(this::toDto);
        } catch (EntityNotFoundException ex) {
            throw new NotFoundException("Entity not found with id: " + id, ex);
        } catch (Exception ex) {
            throw new ServiceException("Error retrieving entity by id: " + id, ex);
        }
    }

    @Override
    public List<D> findAll() throws ServiceException {
        try {
            return repository.findAll().stream()
                    .map(this::toDto)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new ServiceException("Error retrieving all entities", ex);
        }
    }

    @Override
    public void deleteById(UUID id) throws ServiceException {
        try {
            repository.findById(id).ifPresentOrElse(
                    entity -> {
                        // always a BaseEntity now
                        entity.markDeleted(); // logical delete
                        repository.save(entity);
                    },
                    () -> { throw new NotFoundException("Entity not found with id: " + id); }
            );
        } catch (Exception ex) {
            throw new ServiceException("Error deleting entity with id: " + id, ex);
        }
    }

    @Override
    public List<D> search(Specification<?> spec) throws ServiceException {
        try {
            return repository.findAll((Specification<E>) spec).stream()
                    .map(this::toDto)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new ServiceException("Error executing search", ex);
        }
    }
}
