package ir.ipaam.baseclasses;

import org.hibernate.service.spi.ServiceException;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Generic base service interface for CRUD operations with DTOs.
 *
 * @param <D>  DTO type
 */
public interface BaseService<D> {

    D save(D dto) throws ServiceException;

    Optional<D> findById(UUID id) throws ServiceException;

    List<D> findAll() throws ServiceException;

    void deleteById(UUID id) throws ServiceException;

    List<D> search(Specification<?> spec) throws ServiceException;
}
