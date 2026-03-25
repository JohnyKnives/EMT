package mk.ukim.finki.libraryapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import mk.ukim.finki.libraryapi.model.dto.ActivityLogDto;
import mk.ukim.finki.libraryapi.service.ActivityLogService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
public class ActivityLogController {

    private final ActivityLogService activityLogService;

    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }

    @GetMapping
    @Operation(summary = "List activity log entries with pagination")
    public Page<ActivityLogDto> findAll(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return activityLogService.findAll(page, size)
            .map(ActivityLogDto::from);
    }
}
