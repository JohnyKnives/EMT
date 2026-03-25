package mk.ukim.finki.libraryapi.model.dto;

import java.time.LocalDateTime;
import mk.ukim.finki.libraryapi.model.domain.ActivityLog;
import mk.ukim.finki.libraryapi.model.enums.ActivityType;

public record ActivityLogDto(
    Long id,
    String bookName,
    LocalDateTime eventTime,
    ActivityType eventType
) {
    public static ActivityLogDto from(ActivityLog activityLog) {
        return new ActivityLogDto(
            activityLog.getId(),
            activityLog.getBookName(),
            activityLog.getEventTime(),
            activityLog.getEventType()
        );
    }
}
