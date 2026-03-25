package mk.ukim.finki.libraryapi.event;

import java.time.LocalDateTime;

public record BookUnavailableEvent(
    Long bookId,
    String bookName,
    LocalDateTime eventTime
) {
}
