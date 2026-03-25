package mk.ukim.finki.libraryapi.service.impl;

import mk.ukim.finki.libraryapi.model.domain.ActivityLog;
import mk.ukim.finki.libraryapi.repository.ActivityLogRepository;
import mk.ukim.finki.libraryapi.service.ActivityLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ActivityLogServiceImpl implements ActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogServiceImpl(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @Override
    public Page<ActivityLog> findAll(int page, int size) {
        return activityLogRepository.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "eventTime")));
    }
}
