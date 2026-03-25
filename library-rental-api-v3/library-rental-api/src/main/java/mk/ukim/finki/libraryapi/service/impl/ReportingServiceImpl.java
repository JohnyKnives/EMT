package mk.ukim.finki.libraryapi.service.impl;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.BookCategoryStatisticsView;
import mk.ukim.finki.libraryapi.model.domain.BookOverviewView;
import mk.ukim.finki.libraryapi.repository.BookCategoryStatisticsViewRepository;
import mk.ukim.finki.libraryapi.repository.BookOverviewViewRepository;
import mk.ukim.finki.libraryapi.service.ReportingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ReportingServiceImpl implements ReportingService {

    private final BookOverviewViewRepository bookOverviewViewRepository;
    private final BookCategoryStatisticsViewRepository bookCategoryStatisticsViewRepository;

    public ReportingServiceImpl(
        BookOverviewViewRepository bookOverviewViewRepository,
        BookCategoryStatisticsViewRepository bookCategoryStatisticsViewRepository
    ) {
        this.bookOverviewViewRepository = bookOverviewViewRepository;
        this.bookCategoryStatisticsViewRepository = bookCategoryStatisticsViewRepository;
    }

    @Override
    public Page<BookOverviewView> findBookOverviewPage(int page, int size) {
        return bookOverviewViewRepository.findAll(PageRequest.of(page, size, Sort.by("id").ascending()));
    }

    @Override
    public List<BookCategoryStatisticsView> findCategoryStatistics() {
        return bookCategoryStatisticsViewRepository.findAll(Sort.by("category").ascending());
    }
}
