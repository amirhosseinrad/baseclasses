package ir.ipaam.baseclasses;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * Generic base repository for all entities.
 *
 * Provides both CRUD and Specification support.
 *
 * @param <T>  Entity type
 * @param <ID> Identifier type
 */
@NoRepositoryBean
public interface BaseRepository<T, ID>
        extends JpaRepository<T, ID>, JpaSpecificationExecutor<T> {
    // ✅ No extra methods needed — JPA & Specification support already included
}
