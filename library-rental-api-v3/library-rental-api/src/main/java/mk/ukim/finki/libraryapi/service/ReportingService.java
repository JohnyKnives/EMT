package mk.ukim.finki.libraryapi.service;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.BookCategoryStatisticsView;
import mk.ukim.finki.libraryapi.model.domain.BookOverviewView;
import org.springframework.data.domain.Page;

public interface ReportingService {

    Page<BookOverviewView> findBookOverviewPage(int page, int size);

    List<BookCategoryStatisticsView> findCategoryStatistics();
}
