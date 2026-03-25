package mk.ukim.finki.libraryapi.repository;

import mk.ukim.finki.libraryapi.model.domain.BookCategoryStatisticsView;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookCategoryStatisticsViewRepository extends JpaRepository<BookCategoryStatisticsView, BookCategory> {
}
