package mk.ukim.finki.libraryapi.repository.support;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class MaterializedViewMaintenanceRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void refreshBookCategoryStatistics() {
        entityManager.createNativeQuery("REFRESH MATERIALIZED VIEW mv_book_category_stats").executeUpdate();
    }
}
