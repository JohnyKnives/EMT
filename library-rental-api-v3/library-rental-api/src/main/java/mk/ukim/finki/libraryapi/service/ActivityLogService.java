package mk.ukim.finki.libraryapi.service;

import mk.ukim.finki.libraryapi.model.domain.ActivityLog;
import org.springframework.data.domain.Page;

public interface ActivityLogService {

    Page<ActivityLog> findAll(int page, int size);
}
