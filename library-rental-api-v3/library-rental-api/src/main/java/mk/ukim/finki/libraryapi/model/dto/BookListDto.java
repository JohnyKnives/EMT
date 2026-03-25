package mk.ukim.finki.libraryapi.model.dto;

import java.time.LocalDateTime;
import mk.ukim.finki.libraryapi.model.domain.Book;
import mk.ukim.finki.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.libraryapi.model.enums.BookState;

public record BookListDto(
    Long id,
    String name,
    BookCategory category,
    BookState state,
    Integer availableCopies,
    LocalDateTime createdAt,
    Long authorId,
    String authorFullName,
    String authorCountry
) {
    public static BookListDto from(Book book) {
        return new BookListDto(
            book.getId(),
            book.getName(),
            book.getCategory(),
            book.getState(),
            book.getAvailableCopies(),
            book.getCreatedAt(),
            book.getAuthor().getId(),
            book.getAuthor().getName() + " " + book.getAuthor().getSurname(),
            book.getAuthor().getCountry().getName()
        );
    }
}
