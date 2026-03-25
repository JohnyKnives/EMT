package mk.ukim.finki.libraryapi.event;

import java.time.LocalDateTime;

public record BookRentedEvent(
    Long bookId,
    String bookName,
    Integer availableCopies,
    LocalDateTime eventTime
) {
}
