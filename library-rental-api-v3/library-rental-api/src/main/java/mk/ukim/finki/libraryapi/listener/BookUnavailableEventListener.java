package mk.ukim.finki.libraryapi.listener;

import mk.ukim.finki.libraryapi.event.BookUnavailableEvent;
import mk.ukim.finki.libraryapi.model.domain.ActivityLog;
import mk.ukim.finki.libraryapi.model.enums.ActivityType;
import mk.ukim.finki.libraryapi.repository.ActivityLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class BookUnavailableEventListener {

    private static final Logger log = LoggerFactory.getLogger(BookUnavailableEventListener.class);

    private final ActivityLogRepository activityLogRepository;

    public BookUnavailableEventListener(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleBookUnavailable(BookUnavailableEvent event) {
        log.warn("Book became unavailable. bookId={}, bookName={}", event.bookId(), event.bookName());

        activityLogRepository.save(new ActivityLog(
            event.bookName(),
            event.eventTime(),
            ActivityType.BOOK_UNAVAILABLE
        ));
    }
}
