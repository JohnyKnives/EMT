package mk.ukim.finki.libraryapi.model.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "mv_book_category_stats")
public class BookCategoryStatisticsView {

    @Id
    @Enumerated(EnumType.STRING)
    private BookCategory category;

    @Column(name = "total_books")
    private Long totalBooks;

    @Column(name = "total_available_copies")
    private Long totalAvailableCopies;

    @Column(name = "bad_condition_books")
    private Long badConditionBooks;

    public BookCategory getCategory() {
        return category;
    }

    public Long getTotalBooks() {
        return totalBooks;
    }

    public Long getTotalAvailableCopies() {
        return totalAvailableCopies;
    }

    public Long getBadConditionBooks() {
        return badConditionBooks;
    }
}
