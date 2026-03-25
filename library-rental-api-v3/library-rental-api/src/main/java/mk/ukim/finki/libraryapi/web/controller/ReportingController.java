package mk.ukim.finki.libraryapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import mk.ukim.finki.libraryapi.model.dto.BookCategoryStatisticsDto;
import mk.ukim.finki.libraryapi.model.dto.BookOverviewViewDto;
import mk.ukim.finki.libraryapi.service.ReportingService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/book-overview")
    @Operation(summary = "Read book overview data from the database view")
    public Page<BookOverviewViewDto> findBookOverview(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return reportingService.findBookOverviewPage(page, size)
            .map(BookOverviewViewDto::from);
    }

    @GetMapping("/category-statistics")
    @Operation(summary = "Read aggregated category statistics from the materialized view")
    public List<BookCategoryStatisticsDto> findCategoryStatistics() {
        return reportingService.findCategoryStatistics()
            .stream()
            .map(BookCategoryStatisticsDto::from)
            .toList();
    }
}
