package mk.ukim.finki.libraryapi.model.dto;

import mk.ukim.finki.libraryapi.model.domain.BookCategoryStatisticsView;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;

public record BookCategoryStatisticsDto(
    BookCategory category,
    Long totalBooks,
    Long totalAvailableCopies,
    Long badConditionBooks
) {
    public static BookCategoryStatisticsDto from(BookCategoryStatisticsView view) {
        return new BookCategoryStatisticsDto(
            view.getCategory(),
            view.getTotalBooks(),
            view.getTotalAvailableCopies(),
            view.getBadConditionBooks()
        );
    }
}
