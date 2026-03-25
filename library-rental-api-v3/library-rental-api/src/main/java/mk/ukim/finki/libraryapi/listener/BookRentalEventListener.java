package mk.ukim.finki.libraryapi.listener;

import java.util.Objects;
import mk.ukim.finki.libraryapi.event.BookRentedEvent;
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
public class BookRentalEventListener {

    private static final Logger log = LoggerFactory.getLogger(BookRentalEventListener.class);

    private final ActivityLogRepository activityLogRepository;

    public BookRentalEventListener(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleBookRented(BookRentedEvent event) {
        log.info("Book rented successfully. bookId={}, bookName={}, remainingCopies={}",
            event.bookId(),
            event.bookName(),
            event.availableCopies()
        );

        activityLogRepository.save(new ActivityLog(
            event.bookName(),
            event.eventTime(),
            ActivityType.BOOK_RENTED
        ));

        if (Objects.equals(event.availableCopies(), 0)) {
            log.info("Book {} is now unavailable because availableCopies reached 0.", event.bookName());
        }
    }
}
