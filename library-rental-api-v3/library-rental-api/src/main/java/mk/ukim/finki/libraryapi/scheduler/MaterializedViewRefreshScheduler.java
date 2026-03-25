package mk.ukim.finki.libraryapi.scheduler;

import mk.ukim.finki.libraryapi.repository.support.MaterializedViewMaintenanceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MaterializedViewRefreshScheduler {

    private static final Logger log = LoggerFactory.getLogger(MaterializedViewRefreshScheduler.class);

    private final MaterializedViewMaintenanceRepository materializedViewMaintenanceRepository;

    public MaterializedViewRefreshScheduler(MaterializedViewMaintenanceRepository materializedViewMaintenanceRepository) {
        this.materializedViewMaintenanceRepository = materializedViewMaintenanceRepository;
    }

    @Scheduled(fixedDelayString = "${app.materialized-view.refresh-ms:60000}")
    public void refreshMaterializedView() {
        log.info("Starting refresh of materialized view mv_book_category_stats");
        materializedViewMaintenanceRepository.refreshBookCategoryStatistics();
        log.info("Finished refresh of materialized view mv_book_category_stats");
    }
}
